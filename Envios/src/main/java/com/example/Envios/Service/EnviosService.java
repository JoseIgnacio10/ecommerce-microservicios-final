package com.example.Envios.Service;

import com.example.Envios.Client.ProductoClient;
import com.example.Envios.Dto.EnviosDto;
import com.example.Envios.Model.Envios;
import com.example.Envios.Repository.EnviosRepository;
import com.example.Envios.exception.RecursoNoEncontradoException;
import com.example.Envios.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class EnviosService {

    @Autowired
    private EnviosRepository enviosRepository;

    @Autowired
    private ProductoClient productoClient;

    public List<Envios> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los envíos");
        return enviosRepository.findAll();
    }

    public Optional<Envios> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando envío con ID: {}", id);
        return enviosRepository.findById(id);
    }

    public Envios crearEnvio(EnviosDto dto) {
        log.info("[SERVICE] Creando envío para orden ID: {}", dto.getOrdenId());

        validarProducto(dto.getOrdenId());

        Envios nuevoEnvio = new Envios();
        nuevoEnvio.setOrdenId(dto.getOrdenId());
        nuevoEnvio.setDireccion(dto.getDireccion());
        nuevoEnvio.setEstado(dto.getEstado());

        return enviosRepository.save(nuevoEnvio);
    }

    public Optional<Envios> actualizarEnvio(Long id, EnviosDto dto) {
        log.info("[SERVICE] Actualizando envío con ID: {}", id);

        if (!enviosRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el envío con ID: " + id);
        }

        validarProducto(dto.getOrdenId());

        return enviosRepository.findById(id).map(envioExistente -> {
            envioExistente.setOrdenId(dto.getOrdenId());
            envioExistente.setDireccion(dto.getDireccion());
            envioExistente.setEstado(dto.getEstado());
            return enviosRepository.save(envioExistente);
        });
    }

    public boolean eliminarEnvio(Long id) {
        log.info("[SERVICE] Eliminando envío con ID: {}", id);

        if (!enviosRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el envío con ID: " + id);
        }

        enviosRepository.deleteById(id);
        return true;
    }

    private void validarProducto(Long id) {
        try {
            log.info("[FEIGN] Validando producto remoto con ID: {}", id);
            productoClient.obtenerProductoPorId(id);
        } catch (Exception e) {
            log.error("[FEIGN] Error al validar producto remoto con ID: {}", id);
            throw new ValidacionRemotaException("No se pudo validar el producto remoto con ID: " + id);
        }
    }
}