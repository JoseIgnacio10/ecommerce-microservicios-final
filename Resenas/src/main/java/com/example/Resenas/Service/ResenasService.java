package com.example.Resenas.Service;

import com.example.Resenas.Client.ProductoClient;
import com.example.Resenas.Dto.ResenasDto;
import com.example.Resenas.Model.ResenasModel;
import com.example.Resenas.Repository.ResenasRepository;
import com.example.Resenas.exception.RecursoNoEncontradoException;
import com.example.Resenas.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class ResenasService {

    @Autowired
    private ResenasRepository resenasRepository;

    @Autowired
    private ProductoClient productoClient;

    public List<ResenasModel> obtenerTodas() {
        log.info("[SERVICE] Recuperando todas las reseñas");
        return resenasRepository.findAll();
    }

    public Optional<ResenasModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando reseña con ID: {}", id);
        return resenasRepository.findById(id);
    }

    public ResenasModel crearResena(ResenasDto dto) {

        log.info("[SERVICE] Registrando reseña para producto ID: {}", dto.getProductoId());

        validarProducto(dto.getProductoId());

        ResenasModel resena = new ResenasModel();
        resena.setProductoId(dto.getProductoId());
        resena.setUsuarioId(dto.getUsuarioId());
        resena.setCalificacion(dto.getCalificacion());
        resena.setComentario(dto.getComentario());

        return resenasRepository.save(resena);
    }

    public Optional<ResenasModel> actualizarResena(Long id, ResenasDto dto) {

        log.info("[SERVICE] Actualizando reseña ID: {}", id);

        if (!resenasRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró la reseña con ID: " + id);
        }

        validarProducto(dto.getProductoId());

        return resenasRepository.findById(id).map(existente -> {

            existente.setProductoId(dto.getProductoId());
            existente.setUsuarioId(dto.getUsuarioId());
            existente.setCalificacion(dto.getCalificacion());
            existente.setComentario(dto.getComentario());

            return resenasRepository.save(existente);
        });
    }

    public boolean eliminarResena(Long id) {

        log.info("[SERVICE] Eliminando reseña ID: {}", id);

        if (!resenasRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró la reseña con ID: " + id);
        }

        resenasRepository.deleteById(id);
        return true;
    }

    private void validarProducto(Long productoId) {

        try {

            log.info("[FEIGN] Validando producto remoto ID: {}", productoId);

            productoClient.obtenerProductoPorId(productoId);

        } catch (Exception e) {

            log.error("[FEIGN] Error al validar producto remoto.");

            throw new ValidacionRemotaException(
                    "No se pudo validar el producto remoto con ID: " + productoId);

        }

    }

}