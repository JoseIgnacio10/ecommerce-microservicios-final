package com.example.Inventario.Service;

import com.example.Inventario.Client.ProductoClient;
import com.example.Inventario.Dto.InventarioDto;
import com.example.Inventario.Model.InventarioModel;
import com.example.Inventario.Repository.InventarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class InventarioService {

    @Autowired
    private InventarioRepository inventarioRepository;

    @Autowired
    private ProductoClient productoClient;

    public List<InventarioModel> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los registros de inventario");
        return inventarioRepository.findAll();
    }

    public Optional<InventarioModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando inventario con ID: {}", id);
        return inventarioRepository.findById(id);
    }

    public Optional<InventarioModel> obtenerPorProductoId(Long productoId) {
        log.info("[SERVICE] Buscando inventario por producto ID: {}", productoId);
        return inventarioRepository.findByProductoId(productoId);
    }

    public InventarioModel crearInventario(InventarioDto dto) {
        log.info("[SERVICE] Creando inventario para producto ID: {}", dto.getProductoId());

        validarProducto(dto.getProductoId());

        InventarioModel inventario = new InventarioModel();
        inventario.setProductoId(dto.getProductoId());
        inventario.setCantidad(dto.getCantidad());

        return inventarioRepository.save(inventario);
    }

    public Optional<InventarioModel> actualizarInventario(Long id, InventarioDto dto) {
        log.info("[SERVICE] Actualizando inventario con ID: {}", id);

        validarProducto(dto.getProductoId());

        return inventarioRepository.findById(id).map(inventarioExistente -> {
            inventarioExistente.setProductoId(dto.getProductoId());
            inventarioExistente.setCantidad(dto.getCantidad());
            return inventarioRepository.save(inventarioExistente);
        });
    }

    public boolean eliminarInventario(Long id) {
        log.info("[SERVICE] Eliminando inventario con ID: {}", id);

        if (inventarioRepository.existsById(id)) {
            inventarioRepository.deleteById(id);
            return true;
        }

        return false;
    }

    private void validarProducto(Long productoId) {
        try {
            log.info("[FEIGN] Validando producto remoto con ID: {}", productoId);
            productoClient.obtenerProductoPorId(productoId);
        } catch (Exception e) {
            log.error("[FEIGN] Error al validar producto remoto con ID: {}", productoId);
            throw new RuntimeException("No se pudo validar el producto remoto con ID: " + productoId);
        }
    }
}