package com.example.Ordenes;

import com.example.Ordenes.Client.UsuarioClient;
import com.example.Ordenes.Dto.OrdenConUsuarioDto;
import com.example.Ordenes.Dto.OrdenesDto;
import com.example.Ordenes.Dto.UsuarioJsonDto;
import com.example.Ordenes.Model.OrdenesModel;
import com.example.Ordenes.Repository.OrdenesRepository;
import com.example.Ordenes.Service.OrdenesService;
import com.example.Ordenes.exception.RecursoNoEncontradoException;
import com.example.Ordenes.exception.ValidacionRemotaException;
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
class OrdenesServiceTest {

    @Mock
    private OrdenesRepository ordenesRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @InjectMocks
    private OrdenesService ordenesService;

    private OrdenesModel orden;
    private OrdenesDto dto;
    private UsuarioJsonDto usuario;

    @BeforeEach
    void setUp() {

        orden = new OrdenesModel();
        orden.setId(1L);
        orden.setUsuarioId(10L);
        orden.setTotal(35000);
        orden.setEstado("PENDIENTE");

        dto = new OrdenesDto();
        dto.setUsuarioId(10L);
        dto.setTotal(35000);
        dto.setEstado("PENDIENTE");

        usuario = new UsuarioJsonDto();
        usuario.setId(10L);
        usuario.setNombre("Juan Pérez");
        usuario.setCorreo("juan@email.com");
    }

    @Test
    void crearOrden_deberiaGuardarCuandoUsuarioExiste() {

        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(usuario);
        when(ordenesRepository.save(any(OrdenesModel.class))).thenReturn(orden);

        OrdenesModel resultado = ordenesService.crearOrden(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getUsuarioId());
        assertEquals(35000, resultado.getTotal());

        verify(usuarioClient).obtenerUsuarioPorId(10L);
        verify(ordenesRepository).save(any(OrdenesModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarOrden() {

        when(ordenesRepository.findById(1L)).thenReturn(Optional.of(orden));

        Optional<OrdenesModel> resultado = ordenesService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());
        assertEquals(1L, resultado.get().getId());

        verify(ordenesRepository).findById(1L);
    }

    @Test
    void obtenerTodas_deberiaRetornarLista() {

        when(ordenesRepository.findAll()).thenReturn(List.of(orden));

        List<OrdenesModel> resultado = ordenesService.obtenerTodas();

        assertEquals(1, resultado.size());

        verify(ordenesRepository).findAll();
    }

    @Test
    void obtenerPorUsuario_deberiaRetornarLista() {

        when(ordenesRepository.findByUsuarioId(10L)).thenReturn(List.of(orden));

        List<OrdenesModel> resultado = ordenesService.obtenerPorUsuario(10L);

        assertEquals(1, resultado.size());
        assertEquals(10L, resultado.get(0).getUsuarioId());

        verify(ordenesRepository).findByUsuarioId(10L);
    }

    @Test
    void actualizarOrden_deberiaActualizarCuandoExiste() {

        when(ordenesRepository.existsById(1L)).thenReturn(true);
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(usuario);
        when(ordenesRepository.findById(1L)).thenReturn(Optional.of(orden));
        when(ordenesRepository.save(any(OrdenesModel.class))).thenReturn(orden);

        Optional<OrdenesModel> resultado = ordenesService.actualizarOrden(1L, dto);

        assertTrue(resultado.isPresent());

        verify(ordenesRepository).save(any(OrdenesModel.class));
    }

    @Test
    void eliminarOrden_deberiaEliminarCuandoExiste() {

        when(ordenesRepository.existsById(1L)).thenReturn(true);

        boolean eliminado = ordenesService.eliminarOrden(1L);

        assertTrue(eliminado);

        verify(ordenesRepository).deleteById(1L);
    }

    @Test
    void obtenerOrdenConUsuario_deberiaRetornarDtoCompleto() {

        when(ordenesRepository.findById(1L)).thenReturn(Optional.of(orden));
        when(usuarioClient.obtenerUsuarioPorId(10L)).thenReturn(usuario);

        Optional<OrdenConUsuarioDto> resultado = ordenesService.obtenerOrdenConUsuario(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Juan Pérez", resultado.get().getUsuario().getNombre());

        verify(usuarioClient).obtenerUsuarioPorId(10L);
    }

    @Test
    void crearOrden_deberiaLanzarExcepcionSiUsuarioNoExiste() {

        when(usuarioClient.obtenerUsuarioPorId(10L))
                .thenThrow(new RuntimeException());

        assertThrows(ValidacionRemotaException.class,
                () -> ordenesService.crearOrden(dto));
    }

    @Test
    void actualizarOrden_deberiaLanzarExcepcionSiNoExiste() {

        when(ordenesRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> ordenesService.actualizarOrden(99L, dto));
    }

}