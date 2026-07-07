package com.example.Pagos.Controller;

import com.example.Pagos.Dto.PagosDto;
import com.example.Pagos.Model.PagosModel;
import com.example.Pagos.Service.PagosService;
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
@RequestMapping("/api/pagos")
@Tag(name = "Módulo Pagos", description = "Gestión de pagos asociados a órdenes")
public class PagosController {

    @Autowired
    private PagosService pagosService;

    @GetMapping
    @Operation(summary = "Listar pagos")
    @ApiResponse(responseCode = "200", description = "Pagos obtenidos correctamente")
    public ResponseEntity<List<PagosModel>> listar() {
        log.info("[API REST] Listando pagos");
        return ResponseEntity.ok(pagosService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pago por ID")
    @ApiResponse(responseCode = "200", description = "Pago encontrado")
    @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    public ResponseEntity<PagosModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando pago con ID: {}", id);

        return pagosService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/orden/{ordenId}")
    @Operation(summary = "Buscar pagos por orden")
    @ApiResponse(responseCode = "200", description = "Pagos de la orden obtenidos correctamente")
    public ResponseEntity<List<PagosModel>> buscarPorOrden(@PathVariable Long ordenId) {
        log.info("[API REST] Buscando pagos de la orden ID: {}", ordenId);
        return ResponseEntity.ok(pagosService.obtenerPorOrden(ordenId));
    }

    @PostMapping
    @Operation(summary = "Registrar pago")
    @ApiResponse(responseCode = "201", description = "Pago registrado correctamente")
    public ResponseEntity<PagosModel> guardar(@Valid @RequestBody PagosDto dto) {
        log.info("[API REST] Registrando pago");

        PagosModel pago = pagosService.registrarPago(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(pago);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar pago")
    @ApiResponse(responseCode = "200", description = "Pago actualizado correctamente")
    @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    public ResponseEntity<PagosModel> actualizar(@PathVariable Long id,
                                                 @Valid @RequestBody PagosDto dto) {

        log.info("[API REST] Actualizando pago con ID: {}", id);

        return pagosService.actualizarPago(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar pago")
    @ApiResponse(responseCode = "204", description = "Pago eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Pago no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando pago con ID: {}", id);

        boolean eliminado = pagosService.eliminarPago(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}