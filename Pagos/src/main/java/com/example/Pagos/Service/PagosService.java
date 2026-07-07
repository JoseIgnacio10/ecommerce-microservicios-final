package com.example.Pagos.Service;

import com.example.Pagos.Client.OrdenClient;
import com.example.Pagos.Dto.PagosDto;
import com.example.Pagos.Model.PagosModel;
import com.example.Pagos.Repository.PagosRepository;
import com.example.Pagos.exception.RecursoNoEncontradoException;
import com.example.Pagos.exception.ValidacionRemotaException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class PagosService {

    @Autowired
    private PagosRepository pagosRepository;

    @Autowired
    private OrdenClient ordenClient;

    public List<PagosModel> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los pagos");
        return pagosRepository.findAll();
    }

    public Optional<PagosModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando pago con ID: {}", id);
        return pagosRepository.findById(id);
    }

    public List<PagosModel> obtenerPorOrden(Long ordenId) {
        log.info("[SERVICE] Buscando pagos de la orden ID: {}", ordenId);
        return pagosRepository.findByOrdenId(ordenId);
    }

    public PagosModel registrarPago(PagosDto dto) {

        log.info("[SERVICE] Registrando pago para la orden ID: {}", dto.getOrdenId());

        validarOrden(dto.getOrdenId());

        PagosModel pago = new PagosModel();
        pago.setOrdenId(dto.getOrdenId());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setEstado(dto.getEstado());

        return pagosRepository.save(pago);
    }

    public Optional<PagosModel> actualizarPago(Long id, PagosDto dto) {

        log.info("[SERVICE] Actualizando pago ID: {}", id);

        if (!pagosRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el pago con ID: " + id);
        }

        validarOrden(dto.getOrdenId());

        return pagosRepository.findById(id).map(existente -> {

            existente.setOrdenId(dto.getOrdenId());
            existente.setMetodoPago(dto.getMetodoPago());
            existente.setEstado(dto.getEstado());

            return pagosRepository.save(existente);
        });
    }

    public boolean eliminarPago(Long id) {

        log.info("[SERVICE] Eliminando pago ID: {}", id);

        if (!pagosRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el pago con ID: " + id);
        }

        pagosRepository.deleteById(id);
        return true;
    }

    private void validarOrden(Long ordenId) {

        try {

            log.info("[FEIGN] Validando orden remota ID: {}", ordenId);

            ordenClient.obtenerOrdenPorId(ordenId);

        } catch (Exception e) {

            log.error("[FEIGN] Error al validar la orden remota.");

            throw new ValidacionRemotaException(
                    "No se pudo validar la orden remota con ID: " + ordenId);

        }

    }

}