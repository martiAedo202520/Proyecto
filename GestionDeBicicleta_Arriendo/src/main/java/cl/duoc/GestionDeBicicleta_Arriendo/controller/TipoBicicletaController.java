package cl.duoc.GestionDeBicicleta_Arriendo.controller;

import cl.duoc.GestionDeBicicleta_Arriendo.dto.ApiResponse;
import cl.duoc.GestionDeBicicleta_Arriendo.dto.TipoBicicletaRequest;
import cl.duoc.GestionDeBicicleta_Arriendo.dto.TipoBicicletaResponse;
import cl.duoc.GestionDeBicicleta_Arriendo.service.TipoBicicletaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-bicicletas")
@RequiredArgsConstructor
public class TipoBicicletaController {

    private static final Logger log = LoggerFactory.getLogger(TipoBicicletaController.class);
    private final TipoBicicletaService tipoBicicletaService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TipoBicicletaResponse>>> listarTipos() {
        log.info("HTTP GET: Recibida solicitud para listar todos los tipos de bicicleta");
        List<TipoBicicletaResponse> lista = tipoBicicletaService.listarTipos();
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Tipos de bicicleta encontrados correctamente",
                false,
                lista
        ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TipoBicicletaResponse>> obtenerTipoPorId(@PathVariable Long id) {
        log.info("HTTP GET: Recibida solicitud para buscar tipo de bicicleta con ID: {}", id);
        TipoBicicletaResponse response = tipoBicicletaService.obtenerTipoPorId(id);
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Tipo de bicicleta encontrado correctamente",
                false,
                response
        ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TipoBicicletaResponse>> crearTipo(
            @Valid @RequestBody TipoBicicletaRequest request
    ) {
        log.info("HTTP POST: Recibida solicitud para registrar tipo de bicicleta: {}", request.getNombre());
        TipoBicicletaResponse response = tipoBicicletaService.crearTipo(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        HttpStatus.CREATED.value(),
                        "Tipo de bicicleta creado correctamente",
                        false,
                        response
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TipoBicicletaResponse>> actualizarTipo(
            @PathVariable Long id,
            @Valid @RequestBody TipoBicicletaRequest request
    ) {
        log.info("HTTP PUT: Recibida solicitud para actualizar tipo de bicicleta ID: {}", id);
        TipoBicicletaResponse response = tipoBicicletaService.actualizarTipo(id, request);
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Tipo de bicicleta actualizado correctamente",
                false,
                response
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTipo(@PathVariable Long id) {
        log.info("HTTP DELETE: Recibida solicitud para eliminar tipo de bicicleta ID: {}", id);
        tipoBicicletaService.eliminarTipo(id);
        return ResponseEntity.noContent().build();
    }
}
