package com.example.Tracking.Service;

import com.example.Tracking.Client.EnviosClient;
import com.example.Tracking.Dto.TrackingDto;
import com.example.Tracking.Model.TrackingModel;
import com.example.Tracking.Repository.TrackingRepository;
import com.example.Tracking.exception.RecursoNoEncontradoException;
import com.example.Tracking.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class TrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    @Autowired
    private EnviosClient enviosClient;

    public List<TrackingModel> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los puntos de tracking");
        return trackingRepository.findAll();
    }

    public Optional<TrackingModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando tracking con ID: {}", id);
        return trackingRepository.findById(id);
    }

    public TrackingModel crearPunto(TrackingDto dto) {

        log.info("[SERVICE] Creando punto de tracking para envío ID: {}", dto.getEnvioId());

        validarEnvio(dto.getEnvioId());

        TrackingModel tracking = new TrackingModel();
        tracking.setEnvioId(dto.getEnvioId());
        tracking.setUbicacion(dto.getUbicacion());
        tracking.setEstado(dto.getEstado());

        return trackingRepository.save(tracking);
    }

    public Optional<TrackingModel> actualizarPunto(Long id, TrackingDto dto) {

        log.info("[SERVICE] Actualizando tracking ID: {}", id);

        if (!trackingRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el tracking con ID: " + id);
        }

        validarEnvio(dto.getEnvioId());

        return trackingRepository.findById(id).map(tracking -> {

            tracking.setEnvioId(dto.getEnvioId());
            tracking.setUbicacion(dto.getUbicacion());
            tracking.setEstado(dto.getEstado());

            return trackingRepository.save(tracking);
        });
    }

    public boolean eliminarPunto(Long id) {

        log.info("[SERVICE] Eliminando tracking ID: {}", id);

        if (!trackingRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el tracking con ID: " + id);
        }

        trackingRepository.deleteById(id);

        return true;
    }

    private void validarEnvio(Long envioId) {

        try {

            log.info("[FEIGN] Validando envío remoto ID: {}", envioId);

            enviosClient.obtenerEnvioPorId(envioId);

        } catch (Exception e) {

            log.error("[FEIGN] Error al validar envío remoto.");

            throw new ValidacionRemotaException(
                    "No se pudo validar el envío remoto con ID: " + envioId);

        }

    }

}