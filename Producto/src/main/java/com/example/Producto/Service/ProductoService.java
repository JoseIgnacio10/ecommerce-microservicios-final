package com.example.Producto.Service;

import com.example.Producto.Dto.ProductoDto;
import com.example.Producto.Model.ProductoModel;
import com.example.Producto.Repository.ProductoRepository;
import com.example.Producto.exception.RecursoNoEncontradoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<ProductoModel> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los productos");
        return productoRepository.findAll();
    }

    public Optional<ProductoModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando producto con ID: {}", id);
        return productoRepository.findById(id);
    }

    public ProductoModel crearProducto(ProductoDto dto) {
        log.info("[SERVICE] Creando producto: {}", dto.getNombre());

        ProductoModel producto = new ProductoModel();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());

        return productoRepository.save(producto);
    }

    public Optional<ProductoModel> actualizarProducto(Long id, ProductoDto dto) {
        log.info("[SERVICE] Actualizando producto con ID: {}", id);

        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el producto con ID: " + id);
        }

        return productoRepository.findById(id).map(productoExistente -> {
            productoExistente.setNombre(dto.getNombre());
            productoExistente.setPrecio(dto.getPrecio());
            return productoRepository.save(productoExistente);
        });
    }

    public boolean eliminarProducto(Long id) {
        log.info("[SERVICE] Eliminando producto con ID: {}", id);

        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el producto con ID: " + id);
        }

        productoRepository.deleteById(id);
        return true;
    }
}