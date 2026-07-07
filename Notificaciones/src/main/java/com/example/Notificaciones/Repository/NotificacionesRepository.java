package com.example.Notificaciones.Repository;

import com.example.Notificaciones.Model.NotificacionesModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificacionesRepository extends JpaRepository<NotificacionesModel, Long> {

    List<NotificacionesModel> findByUsuarioId(Long usuarioId);

}