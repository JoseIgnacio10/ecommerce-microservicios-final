package com.example.Inventario.Controller;

import com.example.Inventario.Dto.InventarioDto;
import com.example.Inventario.Model.InventarioModel;
import com.example.Inventario.Service.InventarioService;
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
@RequestMapping("/api/inventarios")
@Tag(name = "Módulo Inventario", description = "Gestión del inventario y control de stock")
public class InventarioController {

    @Autowired
    private InventarioService inventarioService;

    @GetMapping
    @Operation(summary = "Listar inventario")
    @ApiResponse(responseCode = "200", description = "Inventario obtenido correctamente")
    public ResponseEntity<List<InventarioModel>> listar() {
        log.info("[API REST] Listando inventario");
        return ResponseEntity.ok(inventarioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar inventario por ID")
    @ApiResponse(responseCode = "200", description = "Registro encontrado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    public ResponseEntity<InventarioModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando inventario con ID: {}", id);

        return inventarioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/producto/{productoId}")
    @Operation(summary = "Buscar inventario por producto")
    @ApiResponse(responseCode = "200", description = "Registro encontrado")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    public ResponseEntity<InventarioModel> buscarPorProducto(@PathVariable Long productoId) {
        log.info("[API REST] Buscando inventario por producto ID: {}", productoId);

        return inventarioService.obtenerPorProductoId(productoId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear inventario")
    @ApiResponse(responseCode = "201", description = "Inventario creado correctamente")
    public ResponseEntity<InventarioModel> guardar(@Valid @RequestBody InventarioDto dto) {
        log.info("[API REST] Creando inventario");

        InventarioModel inventario = inventarioService.crearInventario(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(inventario);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar inventario")
    @ApiResponse(responseCode = "200", description = "Inventario actualizado correctamente")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    public ResponseEntity<InventarioModel> actualizar(@PathVariable Long id,
                                                      @Valid @RequestBody InventarioDto dto) {

        log.info("[API REST] Actualizando inventario con ID: {}", id);

        return inventarioService.actualizarInventario(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar inventario")
    @ApiResponse(responseCode = "204", description = "Inventario eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando inventario con ID: {}", id);

        boolean eliminado = inventarioService.eliminarInventario(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}