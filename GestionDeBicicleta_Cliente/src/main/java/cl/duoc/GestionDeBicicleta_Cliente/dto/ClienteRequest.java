package cl.duoc.GestionDeBicicleta_Cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteRequest {

    @NotBlank(message = "El RUT es obligatorio.")
    @Pattern(regexp = "^[0-9]{7,8}-[0-9kK]{1}$", message = "El formato del RUT debe ser sin puntos y con guión (ej: 12345678-9).")
    private String rut;

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres.")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio.")
    @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres.")
    private String apellido;

    @NotBlank(message = "El correo electrónico es obligatorio.")
    @Email(message = "Debe ingresar un formato de correo electrónico válido.")
    private String email;

    @NotBlank(message = "El teléfono es obligatorio.")
    private String telefono;

    private String direccion; // Opcional, no requiere anotación obligatoria

    @NotNull(message = "El estado activo/inactivo es obligatorio.")
    private Boolean activo;
}