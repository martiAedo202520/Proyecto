package cl.duoc.GestionDeBicicleta_Arriendo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TipoBicicletaRequest {

    @NotBlank(message = "El nombre del tipo de bicicleta es obligatorio")
    @Size(min = 3, max = 30, message = "El nombre debe tener entre 3 y 30 caracteres")
    private String nombre;
}