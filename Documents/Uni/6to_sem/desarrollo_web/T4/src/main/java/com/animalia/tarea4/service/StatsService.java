package com.animalia.tarea4.service;

import com.animalia.tarea4.model.AvisoAdopcion;
import com.animalia.tarea4.repository.AvisoAdopcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale; 
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StatsService {

    @Autowired
    private AvisoAdopcionRepository avisoRepo;

   
    public Map<String, Object> getStatsAvisosPorDia() {
        List<Object[]> results = avisoRepo.countAvisosPorDia();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        List<String> labels = results.stream()
                .map(row -> sdf.format((Date) row[0]))
                .collect(Collectors.toList());
        List<Long> values = results.stream()
                .map(row -> (Long) row[1])
                .collect(Collectors.toList());

        return Map.of("labels", labels, "values", values);
    }

 
    public Map<String, Object> getStatsAvisosPorTipo() {
        List<Object[]> results = avisoRepo.countAvisosPorTipo();
        
        List<String> labels = results.stream()
                .map(row -> ((AvisoAdopcion.TipoMascota) row[0]).name())
                .collect(Collectors.toList());
        List<Long> values = results.stream()
                .map(row -> (Long) row[1])
                .collect(Collectors.toList());

        return Map.of("labels", labels, "values", values);
    }

  
    public Map<String, Object> getStatsAvisosPorMes() {
        List<Object[]> results = avisoRepo.countAvisosPorMesTipo();

      
        String[] mesesNombres = DateFormatSymbols.getInstance(Locale.forLanguageTag("es-ES")).getShortMonths();
        
        
        Map<String, long[]> dataAgrupada = new LinkedHashMap<>();

        for (Object[] row : results) {
            Integer mesNum = (Integer) row[0]; 
            String mesNombre = mesesNombres[mesNum - 1]; 
            AvisoAdopcion.TipoMascota tipo = (AvisoAdopcion.TipoMascota) row[1];
            Long cantidad = (Long) row[2];

   
            dataAgrupada.putIfAbsent(mesNombre, new long[2]); 

            if (tipo == AvisoAdopcion.TipoMascota.perro) {
                dataAgrupada.get(mesNombre)[0] += cantidad;
            } else if (tipo == AvisoAdopcion.TipoMascota.gato) {
                dataAgrupada.get(mesNombre)[1] += cantidad;
            }
        }

        List<String> labels = dataAgrupada.keySet().stream().collect(Collectors.toList());
        List<Long> perros = dataAgrupada.values().stream().map(arr -> arr[0]).collect(Collectors.toList());
        List<Long> gatos = dataAgrupada.values().stream().map(arr -> arr[1]).collect(Collectors.toList());

        return Map.of("labels", labels, "perros", perros, "gatos", gatos);
    }
}