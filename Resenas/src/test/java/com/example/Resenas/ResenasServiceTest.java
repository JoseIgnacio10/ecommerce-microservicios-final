package com.example.Resenas;

import com.example.Resenas.Client.ProductoClient;
import com.example.Resenas.Dto.ResenasDto;
import com.example.Resenas.Model.ResenasModel;
import com.example.Resenas.Repository.ResenasRepository;
import com.example.Resenas.Service.ResenasService;
import com.example.Resenas.exception.RecursoNoEncontradoException;
import com.example.Resenas.exception.ValidacionRemotaException;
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
class ResenasServiceTest {

    @Mock
    private ResenasRepository resenasRepository;

    @Mock
    private ProductoClient productoClient;

    @InjectMocks
    private ResenasService resenasService;

    private ResenasModel resena;
    private ResenasDto dto;

    @BeforeEach
    void setUp() {

        resena = new ResenasModel();
        resena.setId(1L);
        resena.setProductoId(10L);
        resena.setUsuarioId(2L);
        resena.setCalificacion(5);
        resena.setComentario("Excelente producto");

        dto = new ResenasDto();
        dto.setProductoId(10L);
        dto.setUsuarioId(2L);
        dto.setCalificacion(5);
        dto.setComentario("Excelente producto");
    }

    @Test
    void crearResena_deberiaGuardarCuandoProductoExiste() {

        when(productoClient.obtenerProductoPorId(10L)).thenReturn(new Object());
        when(resenasRepository.save(any(ResenasModel.class))).thenReturn(resena);

        ResenasModel resultado = resenasService.crearResena(dto);

        assertNotNull(resultado);
        assertEquals(10L, resultado.getProductoId());
        assertEquals(5, resultado.getCalificacion());

        verify(productoClient).obtenerProductoPorId(10L);
        verify(resenasRepository).save(any(ResenasModel.class));
    }

    @Test
    void obtenerPorId_deberiaRetornarResenaCuandoExiste() {

        when(resenasRepository.findById(1L)).thenReturn(Optional.of(resena));

        Optional<ResenasModel> resultado = resenasService.obtenerPorId(1L);

        assertTrue(resultado.isPresent());

        verify(resenasRepository).findById(1L);
    }

    @Test
    void obtenerTodas_deberiaRetornarLista() {

        when(resenasRepository.findAll()).thenReturn(List.of(resena));

        List<ResenasModel> resultado = resenasService.obtenerTodas();

        assertEquals(1, resultado.size());

        verify(resenasRepository).findAll();
    }

    @Test
    void actualizarResena_deberiaActualizarCuandoExiste() {

        when(resenasRepository.existsById(1L)).thenReturn(true);
        when(productoClient.obtenerProductoPorId(10L)).thenReturn(new Object());
        when(resenasRepository.findById(1L)).thenReturn(Optional.of(resena));
        when(resenasRepository.save(any(ResenasModel.class))).thenReturn(resena);

        Optional<ResenasModel> resultado = resenasService.actualizarResena(1L, dto);

        assertTrue(resultado.isPresent());

        verify(productoClient).obtenerProductoPorId(10L);
        verify(resenasRepository).save(any(ResenasModel.class));
    }

    @Test
    void eliminarResena_deberiaEliminarCuandoExiste() {

        when(resenasRepository.existsById(1L)).thenReturn(true);

        boolean resultado = resenasService.eliminarResena(1L);

        assertTrue(resultado);

        verify(resenasRepository).deleteById(1L);
    }

    @Test
    void actualizarResena_deberiaLanzarExcepcionSiNoExiste() {

        when(resenasRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNoEncontradoException.class,
                () -> resenasService.actualizarResena(99L, dto));

        verify(resenasRepository, never()).save(any());
    }

    @Test
    void crearResena_deberiaLanzarExcepcionSiProductoNoExiste() {

        when(productoClient.obtenerProductoPorId(10L))
                .thenThrow(new RuntimeException("Producto no encontrado"));

        assertThrows(ValidacionRemotaException.class,
                () -> resenasService.crearResena(dto));

        verify(resenasRepository, never()).save(any());
    }
}