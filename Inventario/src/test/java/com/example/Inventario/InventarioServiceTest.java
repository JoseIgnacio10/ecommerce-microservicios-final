package com.example.Inventario;

import com.example.Inventario.Client.ProductoClient;
import com.example.Inventario.Dto.InventarioDto;
import com.example.Inventario.Model.InventarioModel;
import com.example.Inventario.Repository.InventarioRepository;
import com.example.Inventario.Service.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @Mock
    private ProductoClient productoClient;

    @InjectMocks
    private InventarioService inventarioService;

    private InventarioModel inventario;
    private InventarioDto dto;

    @BeforeEach
    void setUp() {
        inventario = new InventarioModel();
        inventario.setId(1L);
        inventario.setProductoId(10L);
        inventario.setCantidad(25);

        dto = new InventarioDto();
        dto.setProductoId(10L);
        dto.setCantidad(25);
    }

    @Test
    void crearInventario_deberiaGuardarInventarioCuandoProductoExiste() {
        when(productoClient.obtenerProductoPorId(10L)).thenReturn(new Object());
        when(inventarioRepository.save(any(InventarioModel.class))).thenReturn(inventario);

        InventarioModel resultado = inventarioService.crearInventario(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getProductoId());
        assertEquals(25, resultado.getCantidad());

        verify(productoClient, times(1)).obtenerProductoPorId(10L);
        verify(inventarioRepository, times(1)).save(any(InventarioModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarInventarioCuandoExiste() {
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventario));

        Optional<InventarioModel> resultado = inventarioService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(inventarioRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorProductoId_deberiaRetornarInventarioCuandoExiste() {
        when(inventarioRepository.findByProductoId(10L)).thenReturn(Optional.of(inventario));

        Optional<InventarioModel> resultado = inventarioService.obtenerPorProductoId(10L);

        assertTrue(resultado.isPresent());
        assertEquals(10L, resultado.get().getProductoId());

        verify(inventarioRepository, times(1)).findByProductoId(10L);
    }

    @Test
    void actualizarInventario_deberiaActualizarCuandoExiste() {
        when(productoClient.obtenerProductoPorId(10L)).thenReturn(new Object());
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventario));
        when(inventarioRepository.save(any(InventarioModel.class))).thenReturn(inventario);

        Optional<InventarioModel> resultado = inventarioService.actualizarInventario(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals(25, resultado.get().getCantidad());

        verify(productoClient, times(1)).obtenerProductoPorId(10L);
        verify(inventarioRepository, times(1)).findById(1L);
        verify(inventarioRepository, times(1)).save(any(InventarioModel.class));
    }

    @Test
    void eliminarInventario_deberiaEliminarCuandoExiste() {
        when(inventarioRepository.existsById(1L)).thenReturn(true);
        doNothing().when(inventarioRepository).deleteById(1L);

        boolean resultado = inventarioService.eliminarInventario(1L);

        assertTrue(resultado);

        verify(inventarioRepository, times(1)).existsById(1L);
        verify(inventarioRepository, times(1)).deleteById(1L);
    }

    @Test
    void crearInventario_deberiaLanzarExcepcionCuandoProductoNoExiste() {
        when(productoClient.obtenerProductoPorId(10L)).thenThrow(new RuntimeException("Producto no encontrado"));

        assertThrows(RuntimeException.class, () -> {
            inventarioService.crearInventario(dto);
        });

        verify(productoClient, times(1)).obtenerProductoPorId(10L);
        verify(inventarioRepository, never()).save(any(InventarioModel.class));
    }
}