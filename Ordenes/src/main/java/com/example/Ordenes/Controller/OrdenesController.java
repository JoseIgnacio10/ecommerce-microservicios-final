package com.example.Ordenes.Controller;

import com.example.Ordenes.Dto.OrdenConUsuarioDto;
import com.example.Ordenes.Dto.OrdenesDto;
import com.example.Ordenes.Model.OrdenesModel;
import com.example.Ordenes.Service.OrdenesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/ordenes")
@Tag(name = "Módulo Órdenes", description = "Gestión de órdenes de compra")
public class OrdenesController {

    @Autowired
    private OrdenesService ordenesService;

    @GetMapping
    @Operation(summary = "Listar órdenes")
    @ApiResponse(responseCode = "200", description = "Órdenes obtenidas correctamente")
    public ResponseEntity<List<OrdenesModel>> listar() {
        log.info("[API REST] Listando órdenes");
        return ResponseEntity.ok(ordenesService.obtenerTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar orden por ID")
    @ApiResponse(responseCode = "200", description = "Orden encontrada")
    @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    public ResponseEntity<OrdenesModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando orden con ID: {}", id);

        return ordenesService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    @Operation(summary = "Buscar órdenes por usuario")
    @ApiResponse(responseCode = "200", description = "Órdenes del usuario obtenidas correctamente")
    public ResponseEntity<List<OrdenesModel>> buscarPorUsuario(@PathVariable Long usuarioId) {
        log.info("[API REST] Buscando órdenes del usuario ID: {}", usuarioId);
        return ResponseEntity.ok(ordenesService.obtenerPorUsuario(usuarioId));
    }

    @GetMapping("/{id}/usuario")
    @Operation(summary = "Buscar orden con usuario")
    @ApiResponse(responseCode = "200", description = "Orden con usuario obtenida correctamente")
    @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    public ResponseEntity<OrdenConUsuarioDto> buscarOrdenConUsuario(@PathVariable Long id) {
        log.info("[API REST] Buscando orden con datos de usuario. Orden ID: {}", id);

        return ordenesService.obtenerOrdenConUsuario(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear orden")
    @ApiResponse(responseCode = "201", description = "Orden creada correctamente")
    public ResponseEntity<OrdenesModel> guardar(@Valid @RequestBody OrdenesDto dto) {
        log.info("[API REST] Creando orden");

        OrdenesModel orden = ordenesService.crearOrden(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(orden);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar orden")
    @ApiResponse(responseCode = "200", description = "Orden actualizada correctamente")
    @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    public ResponseEntity<OrdenesModel> actualizar(@PathVariable Long id,
                                                   @Valid @RequestBody OrdenesDto dto) {

        log.info("[API REST] Actualizando orden con ID: {}", id);

        return ordenesService.actualizarOrden(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar orden")
    @ApiResponse(responseCode = "204", description = "Orden eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Orden no encontrada")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando orden con ID: {}", id);

        boolean eliminado = ordenesService.eliminarOrden(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}