package com.animalia.tarea4.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class NotaDTO {

    @NotNull(message = "La nota no puede ser nula.")
    @Min(value = 1, message = "La nota debe ser al menos 1.")
    @Max(value = 7, message = "La nota no puede ser mayor a 7.")
    private Integer nota;

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }
}