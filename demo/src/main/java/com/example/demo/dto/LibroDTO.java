package com.example.demo.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LibroDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200)
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 100)
    private String autor;

    @NotBlank(message = "El ISBN es obligatorio")
    @Pattern(regexp = "\\d{13}", message = "El ISBN debe tener exactamente 13 dígitos")
    private String isbn;

    @NotNull(message = "El año de publicación es obligatorio")
    @Min(value = 1500, message = "El año mínimo es 1500")
    @Max(value = 2026, message = "El año máximo es 2026")
    private Integer anioPublicacion;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    @NotNull(message = "El precio es obligatorio")
    @Min(value = 0, message = "El precio no puede ser negativo")
    private Integer precio;
}
