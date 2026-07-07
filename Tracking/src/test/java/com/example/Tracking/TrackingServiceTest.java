package com.example.Tracking;

import com.example.Tracking.Client.EnviosClient;
import com.example.Tracking.Dto.TrackingDto;
import com.example.Tracking.Model.TrackingModel;
import com.example.Tracking.Repository.TrackingRepository;
import com.example.Tracking.Service.TrackingService;
import com.example.Tracking.exception.RecursoNoEncontradoException;
import com.example.Tracking.exception.ValidacionRemotaException;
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
class TrackingServiceTest {

    @Mock
    private TrackingRepository trackingRepository;

    @Mock
    private EnviosClient enviosClient;

    @InjectMocks
    private TrackingService trackingService;

    private TrackingModel tracking;
    private TrackingDto dto;

    @BeforeEach
    void setUp() {
        tracking = new TrackingModel();
        tracking.setId(1L);
        tracking.setEnvioId(10L);
        tracking.setUbicacion("Centro de Distribución Santiago");
        tracking.setEstado("EN_TRANSITO");

        dto = new TrackingDto();
        dto.setEnvioId(10L);
        dto.setUbicacion("Centro de Distribución Santiago");
        dto.setEstado("EN_TRANSITO");
    }

    @Test
    void crearPunto_deberiaGuardarCuandoEnvioExiste() {
        when(enviosClient.obtenerEnvioPorId(10L)).thenReturn(new Object());
        when(trackingRepository.save(any(TrackingModel.class))).thenReturn(tracking);

        TrackingModel resultado = trackingService.crearPunto(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getEnvioId());
        assertEquals("EN_TRANSITO", resultado.getEstado());

        verify(enviosClient).obtenerEnvioPorId(10L);
        verify(trackingRepository).save(any(TrackingModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarTrackingCuandoExiste() {
        when(trackingRepository.findById(1L)).thenReturn(Optional.of(tracking));

        Optional<TrackingModel> resultado = trackingService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(trackingRepository).findById(1L);
    }

    @Test
    void obtenerTodos_deberiaRetornarLista() {
        when(trackingRepository.findAll()).thenReturn(List.of(tracking));

        List<TrackingModel> resultado = trackingService.obtenerTodos();

        assertEquals(1, resultado.size());
        verify(trackingRepository).findAll();
    }

    @Test
    void actualizarPunto_deberiaActualizarCuandoExiste() {
        when(trackingRepository.existsById(1L)).thenReturn(true);
        when(enviosClient.obtenerEnvioPorId(10L)).thenReturn(new Object());
        when(trackingRepository.findById(1L)).thenReturn(Optional.of(tracking));
        when(trackingRepository.save(any(TrackingModel.class))).thenReturn(tracking);

        Optional<TrackingModel> resultado = trackingService.actualizarPunto(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("EN_TRANSITO", resultado.get().getEstado());

        verify(enviosClient).obtenerEnvioPorId(10L);
        verify(trackingRepository).save(any(TrackingModel.class));
    }

    @Test
    void eliminarPunto_deberiaEliminarCuandoExiste() {
        when(trackingRepository.existsById(1L)).thenReturn(true);

        boolean resultado = trackingService.eliminarPunto(1L);

        assertTrue(resultado);
        verify(trackingRepository).deleteById(1L);
    }

    @Test
    void actualizarPunto_deberiaLanzarExcepcionSiNoExiste() {
        when(trackingRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> trackingService.actualizarPunto(99L, dto));

        verify(trackingRepository, never()).save(any());
    }

    @Test
    void crearPunto_deberiaLanzarExcepcionSiEnvioNoExiste() {
        when(enviosClient.obtenerEnvioPorId(10L))
                .thenThrow(new RuntimeException("Envío no encontrado"));

        assertThrows(ValidacionRemotaException.class,
                () -> trackingService.crearPunto(dto));

        verify(trackingRepository, never()).save(any());
    }
}