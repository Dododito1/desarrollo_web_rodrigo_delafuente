package com.animalia.tarea4.service;

import com.animalia.tarea4.dto.AvisoFormDTO;
import com.animalia.tarea4.model.*;
import com.animalia.tarea4.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AvisoService {

    @Autowired private AvisoAdopcionRepository avisoRepo;
    @Autowired private ComunaRepository comunaRepo;
    @Autowired private RegionRepository regionRepo;
    @Autowired private FotoRepository fotoRepo;
    @Autowired private ContactarPorRepository contactarPorRepo;
    @Autowired private ComentarioRepository comentarioRepo;
    @Autowired private NotaRepository notaRepo; 

    @Value("${spring.servlet.multipart.location}")
    private String uploadDir;

   

    public List<Region> getRegiones() {
        return regionRepo.findAll();
    }

    public List<Comuna> getComunas() {
        return comunaRepo.findAll();
    }

    public List<AvisoAdopcion> getUltimos5Avisos() {
        return avisoRepo.findTop5ByOrderByIdDesc();
    }

    public Page<AvisoAdopcion> getAvisosPaginados(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return avisoRepo.findAll(pageable);
    }
    
    public Double getPromedioNotas(Integer avisoId) {
        return avisoRepo.findAverageNotaByAvisoId(avisoId);
    }

    public AvisoAdopcion getAvisoPorId(Integer id) {
        return avisoRepo.findById(id).orElse(null);
    }


    @Transactional
    public Comentario agregarComentario(Integer avisoId, String nombre, String texto) {
        AvisoAdopcion aviso = getAvisoPorId(avisoId);
        if (aviso == null) {
            throw new RuntimeException("Aviso no encontrado");
        }
        Comentario comentario = new Comentario();
        comentario.setAviso(aviso);
        comentario.setNombre(nombre);
        comentario.setTexto(texto);
        comentario.setFecha(LocalDateTime.now());
        
        return comentarioRepo.save(comentario);
    }

    @Transactional
    public void agregarNota(Integer avisoId, Integer notaValor) {
        if (notaValor < 1 || notaValor > 7) {
            throw new IllegalArgumentException("La nota debe estar entre 1 y 7.");
        }
        AvisoAdopcion aviso = getAvisoPorId(avisoId);
        if (aviso == null) {
            throw new RuntimeException("Aviso no encontrado");
        }
        
        Nota nota = new Nota();
        nota.setAviso(aviso);
        nota.setNota(notaValor);
        
        notaRepo.save(nota);
    }

    public String guardarFoto(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), filePath);

        return uniqueFilename; 
    }

    @Transactional
    public AvisoAdopcion guardarAviso(AvisoFormDTO form, List<MultipartFile> fotos) throws IOException {
        
        Comuna comuna = comunaRepo.findById(form.getComuna())
                .orElseThrow(() -> new RuntimeException("Comuna no encontrada"));

        AvisoAdopcion aviso = new AvisoAdopcion();
        aviso.setComuna(comuna);
        aviso.setSector(form.getSector());
        aviso.setNombre(form.getNombre());
        aviso.setEmail(form.getEmail());
        aviso.setCelular(form.getCelular());
        aviso.setTipo(form.getTipo());
        aviso.setCantidad(form.getCantidad());
        aviso.setEdad(form.getEdad());
        aviso.setDescripcion(form.getDescripcion());
        
       
        aviso.setUnidad_medida(form.getUnidad_medida()); 


        LocalDateTime fechaActual = LocalDateTime.now();
        aviso.setFechaIngreso(fechaActual);
        aviso.setFechaEntrega(fechaActual); 
        
        aviso.setFotos(new ArrayList<>());
        aviso.setContactos(new ArrayList<>());
        aviso.setComentarios(new ArrayList<>());
        aviso.setNotas(new ArrayList<>());

        avisoRepo.save(aviso);

        for (MultipartFile file : fotos) {
            if (!file.isEmpty()) {
                String nombreArchivo = guardarFoto(file); 
                
                Foto foto = new Foto();
                foto.setAviso(aviso);
                foto.setRuta_archivo("uploads");
                foto.setNombre_archivo(nombreArchivo);
                fotoRepo.save(foto);
                aviso.getFotos().add(foto);
            }
        }

        List<ContactarPor.TipoContacto> nombresContacto = form.getContacto_nombre();
        List<String> idsContacto = form.getContacto_identificador();

        if (nombresContacto != null && idsContacto != null && nombresContacto.size() == idsContacto.size()) {
            for (int i = 0; i < nombresContacto.size(); i++) {
                if (idsContacto.get(i) != null && !idsContacto.get(i).trim().isEmpty()) {
                    ContactarPor contacto = new ContactarPor();
                    contacto.setAviso(aviso);
                    contacto.setNombre(nombresContacto.get(i));
                    contacto.setIdentificador(idsContacto.get(i).trim());
                    contactarPorRepo.save(contacto);
                    aviso.getContactos().add(contacto);
                }
            }
        }
        
        return aviso;
    }
}