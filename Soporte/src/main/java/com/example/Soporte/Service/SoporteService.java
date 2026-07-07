package com.example.Soporte.Service;

import com.example.Soporte.Client.UsuarioClient;
import com.example.Soporte.Dto.SoporteDto;
import com.example.Soporte.Model.SoporteModel;
import com.example.Soporte.Repository.SoporteRepository;
import com.example.Soporte.exception.RecursoNoEncontradoException;
import com.example.Soporte.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class SoporteService {

    @Autowired
    private SoporteRepository soporteRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    public List<SoporteModel> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los tickets de soporte");
        return soporteRepository.findAll();
    }

    public Optional<SoporteModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando ticket con ID: {}", id);
        return soporteRepository.findById(id);
    }

    public SoporteModel crearTicket(SoporteDto dto) {

        log.info("[SERVICE] Creando ticket para usuario ID: {}", dto.getUsuarioId());

        validarUsuario(dto.getUsuarioId());

        SoporteModel ticket = new SoporteModel();
        ticket.setUsuarioId(dto.getUsuarioId());
        ticket.setAsunto(dto.getAsunto());
        ticket.setDescripcion(dto.getDescripcion());
        ticket.setEstado(dto.getEstado());

        return soporteRepository.save(ticket);
    }

    public Optional<SoporteModel> actualizarTicket(Long id, SoporteDto dto) {

        log.info("[SERVICE] Actualizando ticket ID: {}", id);

        if (!soporteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el ticket con ID: " + id);
        }

        validarUsuario(dto.getUsuarioId());

        return soporteRepository.findById(id).map(ticket -> {

            ticket.setUsuarioId(dto.getUsuarioId());
            ticket.setAsunto(dto.getAsunto());
            ticket.setDescripcion(dto.getDescripcion());
            ticket.setEstado(dto.getEstado());

            return soporteRepository.save(ticket);
        });
    }

    public boolean eliminarTicket(Long id) {

        log.info("[SERVICE] Eliminando ticket ID: {}", id);

        if (!soporteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el ticket con ID: " + id);
        }

        soporteRepository.deleteById(id);

        return true;
    }

    private void validarUsuario(Long usuarioId) {

        try {

            log.info("[FEIGN] Validando usuario remoto ID: {}", usuarioId);

            usuarioClient.obtenerUsuarioPorId(usuarioId);

        } catch (Exception e) {

            log.error("[FEIGN] Error al validar usuario remoto.");

            throw new ValidacionRemotaException(
                    "No se pudo validar el usuario remoto con ID: " + usuarioId);

        }

    }

}