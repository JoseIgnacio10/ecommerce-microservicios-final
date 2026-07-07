package com.example.Notificaciones.Service;

import com.example.Notificaciones.Client.UsuarioClient;
import com.example.Notificaciones.Dto.NotificacionesDto;
import com.example.Notificaciones.Model.NotificacionesModel;
import com.example.Notificaciones.Repository.NotificacionesRepository;
import com.example.Notificaciones.exception.RecursoNoEncontradoException;
import com.example.Notificaciones.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class NotificacionesService {

    @Autowired
    private NotificacionesRepository notificacionesRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    public List<NotificacionesModel> obtenerTodas() {
        log.info("[SERVICE] Recuperando todas las notificaciones");
        return notificacionesRepository.findAll();
    }

    public Optional<NotificacionesModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando notificación con ID: {}", id);
        return notificacionesRepository.findById(id);
    }

    public List<NotificacionesModel> obtenerPorUsuario(Long usuarioId) {
        log.info("[SERVICE] Buscando notificaciones del usuario: {}", usuarioId);
        return notificacionesRepository.findByUsuarioId(usuarioId);
    }

    public NotificacionesModel registrarNotificacion(NotificacionesDto dto) {
        log.info("[SERVICE] Registrando notificación para usuario: {}", dto.getUsuarioId());

        validarUsuario(dto.getUsuarioId());

        NotificacionesModel notificacion = new NotificacionesModel();
        notificacion.setUsuarioId(dto.getUsuarioId());
        notificacion.setTipo(dto.getTipo());
        notificacion.setMensaje(dto.getMensaje());

        return notificacionesRepository.save(notificacion);
    }

    public Optional<NotificacionesModel> actualizarNotificacion(Long id, NotificacionesDto dto) {
        log.info("[SERVICE] Actualizando notificación ID: {}", id);

        if (!notificacionesRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró la notificación con ID: " + id);
        }

        validarUsuario(dto.getUsuarioId());

        return notificacionesRepository.findById(id).map(existente -> {
            existente.setUsuarioId(dto.getUsuarioId());
            existente.setTipo(dto.getTipo());
            existente.setMensaje(dto.getMensaje());

            return notificacionesRepository.save(existente);
        });
    }

    public boolean eliminarNotificacion(Long id) {
        log.info("[SERVICE] Eliminando notificación ID: {}", id);

        if (!notificacionesRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró la notificación con ID: " + id);
        }

        notificacionesRepository.deleteById(id);
        return true;
    }

    private void validarUsuario(Long usuarioId) {
        try {
            log.info("[FEIGN] Validando usuario remoto ID: {}", usuarioId);
            usuarioClient.obtenerUsuarioPorId(usuarioId);
        } catch (Exception e) {
            log.error("[FEIGN] Error al validar usuario remoto.");
            throw new ValidacionRemotaException("No se pudo validar el usuario remoto con ID: " + usuarioId);
        }
    }
}