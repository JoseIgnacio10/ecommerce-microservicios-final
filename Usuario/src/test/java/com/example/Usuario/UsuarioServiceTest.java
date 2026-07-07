package com.example.Usuario;

import com.example.Usuario.Dto.UsuarioDto;
import com.example.Usuario.Model.UsuarioModel;
import com.example.Usuario.Repository.UsuarioRepository;
import com.example.Usuario.Service.UsuarioService;
import com.example.Usuario.exception.RecursoNoEncontradoException;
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
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    private UsuarioModel usuario;
    private UsuarioDto dto;

    @BeforeEach
    void setUp() {

        usuario = new UsuarioModel();
        usuario.setId(1L);
        usuario.setNombre("José");
        usuario.setEmail("jose@email.com");
        usuario.setPassword("123456");

        dto = new UsuarioDto();
        dto.setNombre("José");
        dto.setEmail("jose@email.com");
        dto.setPassword("123456");
    }

    @Test
    void crearUsuario_deberiaGuardarUsuario() {

        when(usuarioRepository.save(any(UsuarioModel.class))).thenReturn(usuario);

        UsuarioModel resultado = usuarioService.crearUsuario(dto);

        assertNotNull(resultado);
        assertEquals("José", resultado.getNombre());

        verify(usuarioRepository).save(any(UsuarioModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarUsuarioCuandoExiste() {

        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        Optional<UsuarioModel> resultado = usuarioService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());

        verify(usuarioRepository).findById(1L);
    }

    @Test
    void obtenerTodos_deberiaRetornarLista() {

        when(usuarioRepository.findAll()).thenReturn(List.of(usuario));

        List<UsuarioModel> resultado = usuarioService.obtenerTodos();

        assertEquals(1, resultado.size());

        verify(usuarioRepository).findAll();
    }

    @Test
    void actualizarUsuario_deberiaActualizarCuandoExiste() {

        when(usuarioRepository.existsById(1L)).thenReturn(true);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(UsuarioModel.class))).thenReturn(usuario);

        Optional<UsuarioModel> resultado = usuarioService.actualizarUsuario(1L, dto);

        assertTrue(resultado.isPresent());

        verify(usuarioRepository).save(any(UsuarioModel.class));
    }

    @Test
    void eliminarUsuario_deberiaEliminarCuandoExiste() {

        when(usuarioRepository.existsById(1L)).thenReturn(true);

        boolean resultado = usuarioService.eliminarUsuario(1L);

        assertTrue(resultado);

        verify(usuarioRepository).deleteById(1L);
    }

    @Test
    void actualizarUsuario_deberiaLanzarExcepcionSiNoExiste() {

        when(usuarioRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> usuarioService.actualizarUsuario(99L, dto));

        verify(usuarioRepository, never()).save(any());
    }

}