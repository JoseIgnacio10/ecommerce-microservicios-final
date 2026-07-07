package com.example.Producto;

import com.example.Producto.Dto.ProductoDto;
import com.example.Producto.Model.ProductoModel;
import com.example.Producto.Repository.ProductoRepository;
import com.example.Producto.Service.ProductoService;
import com.example.Producto.exception.RecursoNoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    private ProductoModel producto;
    private ProductoDto dto;

    @BeforeEach
    void setUp() {
        producto = new ProductoModel();
        producto.setId(1L);
        producto.setNombre("Notebook Lenovo IdeaPad");
        producto.setPrecio(599990);

        dto = new ProductoDto();
        dto.setNombre("Notebook Lenovo IdeaPad");
        dto.setPrecio(599990);
    }

    @Test
    void crearProducto_deberiaGuardarProducto() {
        when(productoRepository.save(any(ProductoModel.class))).thenReturn(producto);

        ProductoModel resultado = productoService.crearProducto(dto);

        assertNotNull(resultado);
        assertEquals("Notebook Lenovo IdeaPad", resultado.getNombre());
        assertEquals(599990, resultado.getPrecio());

        verify(productoRepository).save(any(ProductoModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarProductoCuandoExiste() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));

        Optional<ProductoModel> resultado = productoService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(productoRepository).findById(1L);
    }

    @Test
    void obtenerTodos_deberiaRetornarLista() {
        when(productoRepository.findAll()).thenReturn(List.of(producto));

        List<ProductoModel> resultado = productoService.obtenerTodos();

        assertEquals(1, resultado.size());
        verify(productoRepository).findAll();
    }

    @Test
    void actualizarProducto_deberiaActualizarCuandoExiste() {
        when(productoRepository.existsById(1L)).thenReturn(true);
        when(productoRepository.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepository.save(any(ProductoModel.class))).thenReturn(producto);

        Optional<ProductoModel> resultado = productoService.actualizarProducto(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("Notebook Lenovo IdeaPad", resultado.get().getNombre());

        verify(productoRepository).existsById(1L);
        verify(productoRepository).save(any(ProductoModel.class));
    }

    @Test
    void actualizarProducto_deberiaLanzarExcepcionSiNoExiste() {
        when(productoRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> productoService.actualizarProducto(99L, dto));

        verify(productoRepository, never()).save(any(ProductoModel.class));
    }

    @Test
    void eliminarProducto_deberiaEliminarCuandoExiste() {
        when(productoRepository.existsById(1L)).thenReturn(true);

        boolean resultado = productoService.eliminarProducto(1L);

        assertTrue(resultado);
        verify(productoRepository).deleteById(1L);
    }

    @Test
    void eliminarProducto_deberiaLanzarExcepcionSiNoExiste() {
        when(productoRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> productoService.eliminarProducto(99L));

        verify(productoRepository, never()).deleteById(99L);
    }
}