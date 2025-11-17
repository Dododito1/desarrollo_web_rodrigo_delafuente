package com.animalia.tarea4.dto;

import com.animalia.tarea4.model.AvisoAdopcion;
import com.animalia.tarea4.model.ContactarPor;
import jakarta.validation.constraints.*;

import java.util.List;

public class AvisoFormDTO {

    @NotNull(message = "Debes seleccionar una comuna.")
    private Integer comuna;

    @Size(max = 100, message = "El sector no puede tener más de 100 caracteres.")
    private String sector;

    @NotEmpty(message = "El nombre de contacto es obligatorio.")
    @Size(min = 4, max = 200, message = "El nombre debe tener entre 4 y 200 caracteres.")
    private String nombre;

    @NotEmpty(message = "El email es obligatorio.")
    @Email(message = "El formato del email no es válido.")
    private String email;

    @Pattern(regexp = "^$|^\\+569\\d{8}$", message = "El celular debe estar vacío o tener el formato +569xxxxxxxx.")
    private String celular;

    @NotNull(message = "Debe seleccionar un tipo de mascota.")
    private AvisoAdopcion.TipoMascota tipo;

    @NotNull(message = "La cantidad es obligatoria.")
    @Min(value = 1, message = "La cantidad debe ser un número mayor a cero.")
    private Integer cantidad;

    @NotNull(message = "La edad es obligatoria.")
    @Min(value = 0, message = "La edad no puede ser negativa.")
    private Integer edad;

    @NotNull(message = "Debe seleccionar una unidad de medida para la edad.")
    private AvisoAdopcion.UnidadMedida unidad_medida;

    @Size(max = 1000, message = "La descripción es demasiado larga.")
    private String descripcion;

    private List<ContactarPor.TipoContacto> contacto_nombre;
    private List<String> contacto_identificador;


    public Integer getComuna() { return comuna; }
    public void setComuna(Integer comuna) { this.comuna = comuna; }
    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }
    public AvisoAdopcion.TipoMascota getTipo() { return tipo; }
    public void setTipo(AvisoAdopcion.TipoMascota tipo) { this.tipo = tipo; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public List<ContactarPor.TipoContacto> getContacto_nombre() { return contacto_nombre; }
    public void setContacto_nombre(List<ContactarPor.TipoContacto> contacto_nombre) { this.contacto_nombre = contacto_nombre; }
    public List<String> getContacto_identificador() { return contacto_identificador; }
    public void setContacto_identificador(List<String> contacto_identificador) { this.contacto_identificador = contacto_identificador; }
    public AvisoAdopcion.UnidadMedida getUnidad_medida() { return unidad_medida; }
    public void setUnidad_medida(AvisoAdopcion.UnidadMedida unidad_medida) { this.unidad_medida = unidad_medida; }
}