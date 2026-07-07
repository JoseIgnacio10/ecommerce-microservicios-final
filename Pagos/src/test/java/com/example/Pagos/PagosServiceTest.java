package com.example.Pagos;

import com.example.Pagos.Client.OrdenClient;
import com.example.Pagos.Dto.PagosDto;
import com.example.Pagos.Model.PagosModel;
import com.example.Pagos.Repository.PagosRepository;
import com.example.Pagos.Service.PagosService;
import com.example.Pagos.exception.RecursoNoEncontradoException;
import com.example.Pagos.exception.ValidacionRemotaException;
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
class PagosServiceTest {

    @Mock
    private PagosRepository pagosRepository;

    @Mock
    private OrdenClient ordenClient;

    @InjectMocks
    private PagosService pagosService;

    private PagosModel pago;
    private PagosDto dto;

    @BeforeEach
    void setUp() {
        pago = new PagosModel();
        pago.setId(1L);
        pago.setOrdenId(10L);
        pago.setMetodoPago("TARJETA");
        pago.setEstado("APROBADO");

        dto = new PagosDto();
        dto.setOrdenId(10L);
        dto.setMetodoPago("TARJETA");
        dto.setEstado("APROBADO");
    }

    @Test
    void registrarPago_deberiaGuardarCuandoOrdenExiste() {
        when(ordenClient.obtenerOrdenPorId(10L)).thenReturn(new Object());
        when(pagosRepository.save(any(PagosModel.class))).thenReturn(pago);

        PagosModel resultado = pagosService.registrarPago(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getOrdenId());
        assertEquals("TARJETA", resultado.getMetodoPago());
        assertEquals("APROBADO", resultado.getEstado());

        verify(ordenClient).obtenerOrdenPorId(10L);
        verify(pagosRepository).save(any(PagosModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarPagoCuandoExiste() {
        when(pagosRepository.findById(1L)).thenReturn(Optional.of(pago));

        Optional<PagosModel> resultado = pagosService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(pagosRepository).findById(1L);
    }

    @Test
    void obtenerTodos_deberiaRetornarLista() {
        when(pagosRepository.findAll()).thenReturn(List.of(pago));

        List<PagosModel> resultado = pagosService.obtenerTodos();

        assertEquals(1, resultado.size());
        verify(pagosRepository).findAll();
    }

    @Test
    void obtenerPorOrden_deberiaRetornarLista() {
        when(pagosRepository.findByOrdenId(10L)).thenReturn(List.of(pago));

        List<PagosModel> resultado = pagosService.obtenerPorOrden(10L);

        assertEquals(1, resultado.size());
        assertEquals(10L, resultado.get(0).getOrdenId());

        verify(pagosRepository).findByOrdenId(10L);
    }

    @Test
    void actualizarPago_deberiaActualizarCuandoExiste() {
        when(pagosRepository.existsById(1L)).thenReturn(true);
        when(ordenClient.obtenerOrdenPorId(10L)).thenReturn(new Object());
        when(pagosRepository.findById(1L)).thenReturn(Optional.of(pago));
        when(pagosRepository.save(any(PagosModel.class))).thenReturn(pago);

        Optional<PagosModel> resultado = pagosService.actualizarPago(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("APROBADO", resultado.get().getEstado());

        verify(pagosRepository).existsById(1L);
        verify(ordenClient).obtenerOrdenPorId(10L);
        verify(pagosRepository).save(any(PagosModel.class));
    }

    @Test
    void eliminarPago_deberiaEliminarCuandoExiste() {
        when(pagosRepository.existsById(1L)).thenReturn(true);

        boolean resultado = pagosService.eliminarPago(1L);

        assertTrue(resultado);
        verify(pagosRepository).deleteById(1L);
    }

    @Test
    void actualizarPago_deberiaLanzarExcepcionSiNoExiste() {
        when(pagosRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> pagosService.actualizarPago(99L, dto));

        verify(pagosRepository, never()).save(any(PagosModel.class));
    }

    @Test
    void registrarPago_deberiaLanzarExcepcionSiOrdenNoExiste() {
        when(ordenClient.obtenerOrdenPorId(10L))
                .thenThrow(new RuntimeException("Orden no encontrada"));

        assertThrows(ValidacionRemotaException.class,
                () -> pagosService.registrarPago(dto));

        verify(pagosRepository, never()).save(any(PagosModel.class));
    }
}