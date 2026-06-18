package cl.duoc.GestionDeBicicleta_Arriendo.controller;

import cl.duoc.GestionDeBicicleta_Arriendo.dto.ApiResponse;
import cl.duoc.GestionDeBicicleta_Arriendo.dto.ArriendoRequest;
import cl.duoc.GestionDeBicicleta_Arriendo.dto.ArriendoResponse;
import cl.duoc.GestionDeBicicleta_Arriendo.service.ArriendoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/arriendos")
@RequiredArgsConstructor
public class ArriendoController {

    private static final Logger log = LoggerFactory.getLogger(ArriendoController.class);
    private final ArriendoService arriendoService;

    /*
     * GET /api/v1/arriendos
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ArriendoResponse>>> listarArriendos() {
        log.info("HTTP GET: Recibida solicitud para listar todos los arriendos");
        List<ArriendoResponse> lista = arriendoService.listarArriendos();
        log.info("HTTP GET: Listado enviado exitosamente. Total registros: {}", lista.size());

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Arriendos encontrados correctamente",
                false,
                lista
        ));
    }

    /*
     * GET /api/v1/arriendos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ArriendoResponse>> obtenerArriendo(@PathVariable Long id) {
        log.info("HTTP GET: Recibida solicitud para buscar arriendo con ID: {}", id);
        ArriendoResponse response = arriendoService.obtenerArriendo(id);
        log.info("HTTP GET: Arriendo ID: {} encontrado y enviado", id);

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Arriendo encontrado correctamente",
                false,
                response
        ));
    }

    /*
     * POST /api/v1/arriendos
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ArriendoResponse>> crearArriendo(
            @Valid @RequestBody ArriendoRequest request
    ) {
        log.info("HTTP POST: Recibida solicitud de creación de arriendo para Cliente ID: {}", request.getClienteId());
        ArriendoResponse response = arriendoService.crearArriendo(request);
        log.info("HTTP POST: Arriendo creado exitosamente con el ID asignado: {}", response.getId());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        HttpStatus.CREATED.value(),
                        "Arriendo creado correctamente",
                        false,
                        response
                ));
    }

    /*
     * PUT /api/v1/arriendos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ArriendoResponse>> actualizarArriendo(
            @PathVariable Long id,
            @Valid @RequestBody ArriendoRequest request
    ) {
        log.info("HTTP PUT: Recibida solicitud para actualizar arriendo con ID: {}", id);
        ArriendoResponse response = arriendoService.actualizarArriendo(id, request);
        log.info("HTTP PUT: Arriendo ID: {} actualizado correctamente", id);

        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                "Arriendo actualizado correctamente",
                false,
                response
        ));
    }

    /*
     * DELETE /api/v1/arriendos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarArriendo(@PathVariable Long id) {
        log.info("HTTP DELETE: Recibida solicitud para eliminar arriendo con ID: {}", id);
        arriendoService.eliminarArriendo(id);
        log.info("HTTP DELETE: Arriendo ID: {} eliminado correctamente", id);

        return ResponseEntity.noContent().build();
    }
}