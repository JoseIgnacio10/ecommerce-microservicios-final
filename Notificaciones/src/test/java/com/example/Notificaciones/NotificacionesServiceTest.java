package com.example.Notificaciones;

import com.example.Notificaciones.Client.UsuarioClient;
import com.example.Notificaciones.Dto.NotificacionesDto;
import com.example.Notificaciones.Model.NotificacionesModel;
import com.example.Notificaciones.Repository.NotificacionesRepository;
import com.example.Notificaciones.Service.NotificacionesService;
import com.example.Notificaciones.exception.RecursoNoEncontradoException;
import com.example.Notificaciones.exception.ValidacionRemotaException;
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
class NotificacionesServiceTest {

    @Mock
    private NotificacionesRepository notificacionesRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private NotificacionesService notificacionesService;

    private NotificacionesModel notificacion;
    private NotificacionesDto dto;

    @BeforeEach
    void setUp() {
        notificacion = new NotificacionesModel();
        notificacion.setId(1L);
        notificacion.setUsuarioId(10L);
        notificacion.setTipo("EMAIL");
        notificacion.setMensaje("Su pedido ha sido despachado.");

        dto = new NotificacionesDto();
        dto.setUsuarioId(10L);
        dto.setTipo("EMAIL");
        dto.setMensaje("Su pedido ha sido despachado.");
    }

    @Test
    void registrarNotificacion_deberiaGuardarCuandoUsuarioExiste() {
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(new Object());
        when(notificacionesRepository.save(any(NotificacionesModel.class))).thenReturn(notificacion);

        NotificacionesModel resultado = notificacionesService.registrarNotificacion(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getUsuarioId());
        assertEquals("EMAIL", resultado.getTipo());

        verify(usuarioClient, times(1)).obtenerUsuarioPorId(10L);
        verify(notificacionesRepository, times(1)).save(any(NotificacionesModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarNotificacionCuandoExiste() {
        when(notificacionesRepository.findById(1L)).thenReturn(Optional.of(notificacion));

        Optional<NotificacionesModel> resultado = notificacionesService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(notificacionesRepository, times(1)).findById(1L);
    }

    @Test
    void obtenerPorUsuario_deberiaRetornarListaDeNotificaciones() {
        when(notificacionesRepository.findByUsuarioId(10L)).thenReturn(List.of(notificacion));

        List<NotificacionesModel> resultado = notificacionesService.obtenerPorUsuario(10L);

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        assertEquals(10L, resultado.get(0).getUsuarioId());

        verify(notificacionesRepository, times(1)).findByUsuarioId(10L);
    }

    @Test
    void actualizarNotificacion_deberiaActualizarCuandoExiste() {
        when(notificacionesRepository.existsById(1L)).thenReturn(true);
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(new Object());
        when(notificacionesRepository.findById(1L)).thenReturn(Optional.of(notificacion));
        when(notificacionesRepository.save(any(NotificacionesModel.class))).thenReturn(notificacion);

        Optional<NotificacionesModel> resultado = notificacionesService.actualizarNotificacion(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("EMAIL", resultado.get().getTipo());

        verify(notificacionesRepository, times(1)).existsById(1L);
        verify(usuarioClient, times(1)).obtenerUsuarioPorId(10L);
        verify(notificacionesRepository, times(1)).save(any(NotificacionesModel.class));
    }

    @Test
    void actualizarNotificacion_deberiaLanzarExcepcionCuandoNoExiste() {
        when(notificacionesRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class, () -> {
            notificacionesService.actualizarNotificacion(99L, dto);
        });

        verify(notificacionesRepository, times(1)).existsById(99L);
        verify(notificacionesRepository, never()).save(any(NotificacionesModel.class));
    }

    @Test
    void eliminarNotificacion_deberiaEliminarCuandoExiste() {
        when(notificacionesRepository.existsById(1L)).thenReturn(true);
        doNothing().when(notificacionesRepository).deleteById(1L);

        boolean resultado = notificacionesService.eliminarNotificacion(1L);

        assertTrue(resultado);

        verify(notificacionesRepository, times(1)).existsById(1L);
        verify(notificacionesRepository, times(1)).deleteById(1L);
    }

    @Test
    void registrarNotificacion_deberiaLanzarExcepcionCuandoUsuarioNoExiste() {
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenThrow(new RuntimeException("Usuario no encontrado"));

        assertThrows(ValidacionRemotaException.class, () -> {
            notificacionesService.registrarNotificacion(dto);
        });

        verify(usuarioClient, times(1)).obtenerUsuarioPorId(10L);
        verify(notificacionesRepository, never()).save(any(NotificacionesModel.class));
    }
}