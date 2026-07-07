package com.example.Envios;

import com.example.Envios.Client.ProductoClient;
import com.example.Envios.Dto.EnviosDto;
import com.example.Envios.Model.Envios;
import com.example.Envios.Repository.EnviosRepository;
import com.example.Envios.Service.EnviosService;
import com.example.Envios.exception.RecursoNoEncontradoException;
import com.example.Envios.exception.ValidacionRemotaException;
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
class EnviosServiceTest {

    @Mock
    private EnviosRepository enviosRepository;

    @Mock
    private ProductoClient productoClient;

    @InjectMocks
    private EnviosService enviosService;

    private Envios envio;
    private EnviosDto dto;

    @BeforeEach
    void setUp() {
        envio = new Envios();
        envio.setId(1L);
        envio.setOrdenId(10L);
        envio.setDireccion("Av. Concha y Toro 3400, Puente Alto");
        envio.setEstado("PENDIENTE");

        dto = new EnviosDto();
        dto.setOrdenId(10L);
        dto.setDireccion("Av. Concha y Toro 3400, Puente Alto");
        dto.setEstado("PENDIENTE");
    }

    @Test
    void crearEnvio_deberiaGuardarEnvioCuandoProductoExiste() {
        when(productoClient.obtenerProductoPorId(10L)).thenReturn(new Object());
        when(enviosRepository.save(any(Envios.class))).thenReturn(envio);

        Envios resultado = enviosService.crearEnvio(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getOrdenId());
        assertEquals("PENDIENTE", resultado.getEstado());

        verify(productoClient, times(1)).obtenerProductoPorId(10L);
        verify(enviosRepository, times(1)).save(any(Envios.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarEnvioCuandoExiste() {
        when(enviosRepository.findById(1L)).thenReturn(Optional.of(envio));

        Optional<Envios> resultado = enviosService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(enviosRepository, times(1)).findById(1L);
    }

    @Test
    void actualizarEnvio_deberiaActualizarCuandoExiste() {
        when(enviosRepository.existsById(1L)).thenReturn(true);
        when(productoClient.obtenerProductoPorId(10L)).thenReturn(new Object());
        when(enviosRepository.findById(1L)).thenReturn(Optional.of(envio));
        when(enviosRepository.save(any(Envios.class))).thenReturn(envio);

        Optional<Envios> resultado = enviosService.actualizarEnvio(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("PENDIENTE", resultado.get().getEstado());

        verify(enviosRepository, times(1)).existsById(1L);
        verify(productoClient, times(1)).obtenerProductoPorId(10L);
        verify(enviosRepository, times(1)).save(any(Envios.class));
    }

    @Test
    void actualizarEnvio_deberiaLanzarExcepcionCuandoNoExiste() {
        when(enviosRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class, () -> {
            enviosService.actualizarEnvio(99L, dto);
        });

        verify(enviosRepository, times(1)).existsById(99L);
        verify(enviosRepository, never()).save(any(Envios.class));
    }

    @Test
    void eliminarEnvio_deberiaEliminarCuandoExiste() {
        when(enviosRepository.existsById(1L)).thenReturn(true);
        doNothing().when(enviosRepository).deleteById(1L);

        boolean resultado = enviosService.eliminarEnvio(1L);

        assertTrue(resultado);

        verify(enviosRepository, times(1)).existsById(1L);
        verify(enviosRepository, times(1)).deleteById(1L);
    }

    @Test
    void crearEnvio_deberiaLanzarExcepcionCuandoFallaProductoRemoto() {
        when(productoClient.obtenerProductoPorId(10L)).thenThrow(new RuntimeException("Servicio no disponible"));

        assertThrows(ValidacionRemotaException.class, () -> {
            enviosService.crearEnvio(dto);
        });

        verify(productoClient, times(1)).obtenerProductoPorId(10L);
        verify(enviosRepository, never()).save(any(Envios.class));
    }
}