package com.example.Soporte;

import com.example.Soporte.Client.UsuarioClient;
import com.example.Soporte.Dto.SoporteDto;
import com.example.Soporte.Model.SoporteModel;
import com.example.Soporte.Repository.SoporteRepository;
import com.example.Soporte.Service.SoporteService;
import com.example.Soporte.exception.RecursoNoEncontradoException;
import com.example.Soporte.exception.ValidacionRemotaException;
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
class SoporteServiceTest {

    @Mock
    private SoporteRepository soporteRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private SoporteService soporteService;

    private SoporteModel ticket;
    private SoporteDto dto;

    @BeforeEach
    void setUp() {
        ticket = new SoporteModel();
        ticket.setId(1L);
        ticket.setUsuarioId(10L);
        ticket.setAsunto("No puedo iniciar sesión");
        ticket.setDescripcion("Al intentar ingresar aparece un error.");
        ticket.setEstado("ABIERTO");

        dto = new SoporteDto();
        dto.setUsuarioId(10L);
        dto.setAsunto("No puedo iniciar sesión");
        dto.setDescripcion("Al intentar ingresar aparece un error.");
        dto.setEstado("ABIERTO");
    }

    @Test
    void crearTicket_deberiaGuardarCuandoUsuarioExiste() {
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(new Object());
        when(soporteRepository.save(any(SoporteModel.class))).thenReturn(ticket);

        SoporteModel resultado = soporteService.crearTicket(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getUsuarioId());
        assertEquals("ABIERTO", resultado.getEstado());

        verify(usuarioClient).obtenerUsuarioPorId(10L);
        verify(soporteRepository).save(any(SoporteModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarTicketCuandoExiste() {
        when(soporteRepository.findById(1L)).thenReturn(Optional.of(ticket));

        Optional<SoporteModel> resultado = soporteService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(soporteRepository).findById(1L);
    }

    @Test
    void obtenerTodos_deberiaRetornarLista() {
        when(soporteRepository.findAll()).thenReturn(List.of(ticket));

        List<SoporteModel> resultado = soporteService.obtenerTodos();

        assertEquals(1, resultado.size());
        verify(soporteRepository).findAll();
    }

    @Test
    void actualizarTicket_deberiaActualizarCuandoExiste() {
        when(soporteRepository.existsById(1L)).thenReturn(true);
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(new Object());
        when(soporteRepository.findById(1L)).thenReturn(Optional.of(ticket));
        when(soporteRepository.save(any(SoporteModel.class))).thenReturn(ticket);

        Optional<SoporteModel> resultado = soporteService.actualizarTicket(1L, dto);

        assertTrue(resultado.isPresent());
        assertEquals("ABIERTO", resultado.get().getEstado());

        verify(usuarioClient).obtenerUsuarioPorId(10L);
        verify(soporteRepository).save(any(SoporteModel.class));
    }

    @Test
    void eliminarTicket_deberiaEliminarCuandoExiste() {
        when(soporteRepository.existsById(1L)).thenReturn(true);

        boolean resultado = soporteService.eliminarTicket(1L);

        assertTrue(resultado);
        verify(soporteRepository).deleteById(1L);
    }

    @Test
    void actualizarTicket_deberiaLanzarExcepcionSiNoExiste() {
        when(soporteRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> soporteService.actualizarTicket(99L, dto));

        verify(soporteRepository, never()).save(any());
    }

    @Test
    void crearTicket_deberiaLanzarExcepcionSiUsuarioNoExiste() {
        when(usuarioClient.obtenerUsuarioPorId(10L))
                .thenThrow(new RuntimeException("Usuario no encontrado"));

        assertThrows(ValidacionRemotaException.class,
                () -> soporteService.crearTicket(dto));

        verify(soporteRepository, never()).save(any());
    }
}