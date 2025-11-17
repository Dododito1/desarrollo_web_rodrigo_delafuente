package com.animalia.tarea4.controller;

import com.animalia.tarea4.dto.NotaDTO; 
import com.animalia.tarea4.service.AvisoService;
import com.animalia.tarea4.service.StatsService;

import jakarta.validation.Valid; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api") 
public class ApiController {

    @Autowired
    private StatsService statsService;

    @Autowired
    private AvisoService avisoService;


    @GetMapping("/stats/avisos-por-dia")
    public Map<String, Object> getStatsAvisosPorDia() {
        return statsService.getStatsAvisosPorDia();
    }

    @GetMapping("/stats/avisos-por-tipo")
    public Map<String, Object> getStatsAvisosPorTipo() {
        return statsService.getStatsAvisosPorTipo();
    }

    @GetMapping("/stats/avisos-por-mes")
    public Map<String, Object> getStatsAvisosPorMes() {
        return statsService.getStatsAvisosPorMes();
    }


    @PostMapping("/aviso/{id}/evaluar")
    public ResponseEntity<Map<String, Object>> evaluarAviso(
            @PathVariable("id") Integer avisoId,
            @Valid @RequestBody NotaDTO notaDTO,
            BindingResult bindingResult) {

 
        if (bindingResult.hasErrors()) {
       
            String errorMsg = bindingResult.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
            
            return new ResponseEntity<>(
                Map.of("success", false, "message", errorMsg), 
                HttpStatus.BAD_REQUEST
            );
        }

        try {
            avisoService.agregarNota(avisoId, notaDTO.getNota());


            Double nuevoPromedio = avisoService.getPromedioNotas(avisoId);
            String promedioFormateado = (nuevoPromedio != null) ? 
                String.format("%.1f", nuevoPromedio) : "-";


            return new ResponseEntity<>(
                Map.of("success", true, "nuevoPromedio", promedioFormateado), 
                HttpStatus.OK
            );

        } catch (Exception e) {

            return new ResponseEntity<>(
                Map.of("success", false, "message", "Error interno al guardar la nota."), 
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}