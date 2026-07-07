package com.example.Resenas.Controller;

import com.example.Resenas.Dto.ResenasDto;
import com.example.Resenas.Model.ResenasModel;
import com.example.Resenas.Service.ResenasService;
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
@RequestMapping("/api/resenas")
@Tag(name = "Módulo Reseñas", description = "Gestión de reseñas y calificaciones de productos")
public class ResenasController {

    @Autowired
    private ResenasService resenasService;

    @GetMapping
    @Operation(summary = "Listar reseñas")
    @ApiResponse(responseCode = "200", description = "Reseñas obtenidas correctamente")
    public ResponseEntity<List<ResenasModel>> listar() {
        log.info("[API REST] Listando reseñas");
        return ResponseEntity.ok(resenasService.obtenerTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar reseña por ID")
    @ApiResponse(responseCode = "200", description = "Reseña encontrada")
    @ApiResponse(responseCode = "404", description = "Reseña no encontrada")
    public ResponseEntity<ResenasModel> buscarPorId(@PathVariable Long id) {
        log.info("[API REST] Buscando reseña con ID: {}", id);

        return resenasService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear reseña")
    @ApiResponse(responseCode = "201", description = "Reseña creada correctamente")
    public ResponseEntity<ResenasModel> guardar(@Valid @RequestBody ResenasDto dto) {
        log.info("[API REST] Creando reseña");

        ResenasModel resena = resenasService.crearResena(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(resena);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar reseña")
    @ApiResponse(responseCode = "200", description = "Reseña actualizada correctamente")
    @ApiResponse(responseCode = "404", description = "Reseña no encontrada")
    public ResponseEntity<ResenasModel> actualizar(@PathVariable Long id,
                                                   @Valid @RequestBody ResenasDto dto) {

        log.info("[API REST] Actualizando reseña con ID: {}", id);

        return resenasService.actualizarResena(id, dto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar reseña")
    @ApiResponse(responseCode = "204", description = "Reseña eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Reseña no encontrada")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        log.info("[API REST] Eliminando reseña con ID: {}", id);

        boolean eliminado = resenasService.eliminarResena(id);

        if (!eliminado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}