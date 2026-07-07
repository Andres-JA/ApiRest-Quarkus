package epn.web;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Producto extends PanacheEntity {
    @NotBlank(message = "El nombre es obligatorio")
    public String nombre;

    public String descripcion;

    @Min(value = 0, message = "El precio debe ser mayor o igual a 0")
    public Double precio;

    @Min(value = 0, message = "El stock debe ser mayor o igual a 0")
    public Integer stock;
}
