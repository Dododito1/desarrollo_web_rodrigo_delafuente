package com.animalia.tarea4.controller;

import com.animalia.tarea4.dto.AvisoFormDTO;
import com.animalia.tarea4.model.AvisoAdopcion;
import com.animalia.tarea4.model.Comuna;
import com.animalia.tarea4.service.AvisoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.List;
import java.util.Map; 

@Controller
public class WebController {

    @Autowired
    private AvisoService avisoService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("avisos", avisoService.getUltimos5Avisos());
        return "index";
    }

    @GetMapping("/listado-avisos")
    public String listadoAvisos(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<AvisoAdopcion> paginacion = avisoService.getAvisosPaginados(page, 10);
        model.addAttribute("paginacion", paginacion);

        Map<Integer, Double> promedios = new HashMap<>();
        for (AvisoAdopcion aviso : paginacion.getContent()) {
            promedios.put(aviso.getId(), avisoService.getPromedioNotas(aviso.getId()));
        }
        model.addAttribute("promedios", promedios);

        return "listado_avisos";
    }


    @GetMapping("/detalle/{avisoId}")
    public String detalleAviso(@PathVariable("avisoId") Integer avisoId, Model model) {
        AvisoAdopcion aviso = avisoService.getAvisoPorId(avisoId);
        if (aviso == null) {
            return "redirect:/listado-avisos";
        }
        model.addAttribute("aviso", aviso);
        return "detalle_aviso";
    }

  
    @PostMapping("/detalle/{avisoId}/comentar")
    public String agregarComentario(@PathVariable("avisoId") Integer avisoId,
                                    @RequestParam("nombre") String nombre,
                                    @RequestParam("texto") String texto,
                                    RedirectAttributes redirectAttributes) {
        try {
            if(nombre == null || nombre.trim().isEmpty() || nombre.length() > 80 ||
               texto == null || texto.trim().isEmpty() || texto.length() > 300) {
                 redirectAttributes.addFlashAttribute("error", "Datos del comentario inválidos.");
                 return "redirect:/detalle/" + avisoId;
            }
            
            avisoService.agregarComentario(avisoId, nombre.trim(), texto.trim());
            redirectAttributes.addFlashAttribute("success", "Comentario agregado con éxito.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al agregar comentario.");
        }
        return "redirect:/detalle/" + avisoId;
    }

   
    @GetMapping("/estadisticas")
    public String estadisticas() {
        return "estadisticas";
    }

 
    @GetMapping("/agregar-aviso")
    public String agregarAvisoForm(Model model) {
        if (!model.containsAttribute("avisoFormDTO")) {
            model.addAttribute("avisoFormDTO", new AvisoFormDTO());
        }
        model.addAttribute("regiones", avisoService.getRegiones());
        model.addAttribute("comunas", avisoService.getComunas());
        return "agregar_aviso";
    }

    @PostMapping("/agregar-aviso")
    public String agregarAvisoSubmit(
            @Valid @ModelAttribute("avisoFormDTO") AvisoFormDTO avisoFormDTO,
            BindingResult bindingResult,
            @RequestParam("foto") List<MultipartFile> fotos,
            Model model,
            RedirectAttributes redirectAttributes) {


        boolean fotosValidas = true;
        if (fotos.isEmpty() || fotos.stream().allMatch(MultipartFile::isEmpty)) {
            bindingResult.addError(new ObjectError("avisoFormDTO", "Debes subir al menos una foto."));
            fotosValidas = false;
        }
        if (fotos.size() > 5) {
            bindingResult.addError(new ObjectError("avisoFormDTO", "No puedes subir más de 5 fotos."));
            fotosValidas = false;
        }
        for (MultipartFile foto : fotos) {
            if (!foto.isEmpty()) {
                if (foto.getSize() > 3 * 1024 * 1024) { 
                    bindingResult.addError(new ObjectError("avisoFormDTO", "El archivo " + foto.getOriginalFilename() + " es demasiado grande (máx 3MB)."));
                    fotosValidas = false;
                }
                String mimeType = foto.getContentType();
                if (mimeType == null || !List.of("image/jpeg", "image/png", "image/gif").contains(mimeType)) {
                     bindingResult.addError(new ObjectError("avisoFormDTO", "El archivo " + foto.getOriginalFilename() + " tiene un formato no permitido."));
                     fotosValidas = false;
                }
            }
        }

 
        if (bindingResult.hasErrors() || !fotosValidas) {
            
            List<Comuna> todasLasComunas = avisoService.getComunas();
            model.addAttribute("regiones", avisoService.getRegiones());
            model.addAttribute("comunas", todasLasComunas); 

            if (avisoFormDTO.getComuna() != null) {
                todasLasComunas.stream()
                    .filter(c -> c.getId().equals(avisoFormDTO.getComuna()))
                    .findFirst()
                    .ifPresent(comuna -> {
                        model.addAttribute("selectedRegionId", comuna.getRegionId());
                    });
            }
            
            return "agregar_aviso"; 
        }

   
        try {
            avisoService.guardarAviso(avisoFormDTO, fotos);
            redirectAttributes.addFlashAttribute("success", "¡Aviso de adopción agregado con éxito!");
            return "redirect:/"; 
        } catch (Exception e) {
            e.printStackTrace(); 
            
            model.addAttribute("regiones", avisoService.getRegiones());
            model.addAttribute("comunas", avisoService.getComunas());
            bindingResult.addError(new ObjectError("avisoFormDTO", "Error interno al guardar el aviso. Intente de nuevo."));
            
            return "agregar_aviso";
        }
    }
}