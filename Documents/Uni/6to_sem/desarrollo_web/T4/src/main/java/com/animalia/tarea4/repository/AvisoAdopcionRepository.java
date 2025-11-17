package com.animalia.tarea4.repository;

import com.animalia.tarea4.model.AvisoAdopcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvisoAdopcionRepository extends JpaRepository<AvisoAdopcion, Integer> {
    
    List<AvisoAdopcion> findTop5ByOrderByIdDesc();
    
    @Query("SELECT AVG(n.nota) FROM Nota n WHERE n.aviso.id = :avisoId")
    Double findAverageNotaByAvisoId(Integer avisoId);

    @Query("SELECT FUNCTION('DATE', a.fechaIngreso) AS dia, COUNT(a) AS cantidad " +
           "FROM AvisoAdopcion a " +
           "GROUP BY dia " +
           "ORDER BY dia")
    List<Object[]> countAvisosPorDia(); 

 
    @Query("SELECT a.tipo AS tipo, COUNT(a) AS cantidad " +
           "FROM AvisoAdopcion a " +
           "WHERE a.tipo IN ('perro', 'gato') " +
           "GROUP BY a.tipo")
    List<Object[]> countAvisosPorTipo(); 

   
    @Query("SELECT FUNCTION('MONTH', a.fechaIngreso) AS mes, a.tipo AS tipo, COUNT(a) AS cantidad " +
           "FROM AvisoAdopcion a " +
           "WHERE a.tipo IN ('perro', 'gato') " +
           "GROUP BY mes, tipo " +
           "ORDER BY mes")
    List<Object[]> countAvisosPorMesTipo(); 
}