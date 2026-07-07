package com.example.Ordenes.Service;

import com.example.Ordenes.Client.UsuarioClient;
import com.example.Ordenes.Dto.OrdenConUsuarioDto;
import com.example.Ordenes.Dto.OrdenesDto;
import com.example.Ordenes.Dto.UsuarioJsonDto;
import com.example.Ordenes.Model.OrdenesModel;
import com.example.Ordenes.Repository.OrdenesRepository;
import com.example.Ordenes.exception.RecursoNoEncontradoException;
import com.example.Ordenes.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class OrdenesService {

    @Autowired
    private OrdenesRepository ordenesRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    public List<OrdenesModel> obtenerTodas() {
        log.info("[SERVICE] Recuperando todas las órdenes");
        return ordenesRepository.findAll();
    }

    public Optional<OrdenesModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando orden con ID: {}", id);
        return ordenesRepository.findById(id);
    }

    public List<OrdenesModel> obtenerPorUsuario(Long usuarioId) {
        log.info("[SERVICE] Buscando órdenes del usuario ID: {}", usuarioId);
        return ordenesRepository.findByUsuarioId(usuarioId);
    }

    public OrdenesModel crearOrden(OrdenesDto dto) {
        log.info("[SERVICE] Creando orden para usuario ID: {}", dto.getUsuarioId());

        validarUsuario(dto.getUsuarioId());

        OrdenesModel orden = new OrdenesModel();
        orden.setUsuarioId(dto.getUsuarioId());
        orden.setTotal(dto.getTotal());
        orden.setEstado(dto.getEstado());

        return ordenesRepository.save(orden);
    }

    public Optional<OrdenesModel> actualizarOrden(Long id, OrdenesDto dto) {
        log.info("[SERVICE] Actualizando orden ID: {}", id);

        if (!ordenesRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró la orden con ID: " + id);
        }

        validarUsuario(dto.getUsuarioId());

        return ordenesRepository.findById(id).map(ordenExistente -> {
            ordenExistente.setUsuarioId(dto.getUsuarioId());
            ordenExistente.setTotal(dto.getTotal());
            ordenExistente.setEstado(dto.getEstado());
            return ordenesRepository.save(ordenExistente);
        });
    }

    public boolean eliminarOrden(Long id) {
        log.info("[SERVICE] Eliminando orden ID: {}", id);

        if (!ordenesRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró la orden con ID: " + id);
        }

        ordenesRepository.deleteById(id);
        return true;
    }

    public Optional<OrdenConUsuarioDto> obtenerOrdenConUsuario(Long id) {
        log.info("[SERVICE] Buscando orden con datos del usuario. Orden ID: {}", id);

        return ordenesRepository.findById(id).map(orden -> {
            UsuarioJsonDto usuario = obtenerUsuarioRemoto(orden.getUsuarioId());

            OrdenConUsuarioDto dto = new OrdenConUsuarioDto();
            dto.setId(orden.getId());
            dto.setUsuarioId(orden.getUsuarioId());
            dto.setTotal(orden.getTotal());
            dto.setEstado(orden.getEstado());
            dto.setUsuario(usuario);

            return dto;
        });
    }

    private void validarUsuario(Long usuarioId) {
        obtenerUsuarioRemoto(usuarioId);
    }

    private UsuarioJsonDto obtenerUsuarioRemoto(Long usuarioId) {
        try {
            log.info("[FEIGN] Validando usuario remoto ID: {}", usuarioId);
            return usuarioClient.obtenerUsuarioPorId(usuarioId);
        } catch (Exception e) {
            log.error("[FEIGN] Error al validar usuario remoto ID: {}", usuarioId);
            throw new ValidacionRemotaException("No se pudo validar el usuario remoto con ID: " + usuarioId);
        }
    }
}