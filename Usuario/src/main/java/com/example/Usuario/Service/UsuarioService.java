package com.example.Usuario.Service;

import com.example.Usuario.Dto.UsuarioDto;
import com.example.Usuario.Model.UsuarioModel;
import com.example.Usuario.Repository.UsuarioRepository;
import com.example.Usuario.exception.RecursoNoEncontradoException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<UsuarioModel> obtenerTodos() {
        log.info("[SERVICE] Recuperando todos los usuarios");
        return usuarioRepository.findAll();
    }

    public Optional<UsuarioModel> obtenerPorId(Long id) {
        log.info("[SERVICE] Buscando usuario con ID: {}", id);
        return usuarioRepository.findById(id);
    }

    public UsuarioModel crearUsuario(UsuarioDto dto) {
        log.info("[SERVICE] Creando usuario con email: {}", dto.getEmail());

        UsuarioModel usuario = new UsuarioModel();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());

        return usuarioRepository.save(usuario);
    }

    public Optional<UsuarioModel> actualizarUsuario(Long id, UsuarioDto dto) {
        log.info("[SERVICE] Actualizando usuario con ID: {}", id);

        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el usuario con ID: " + id);
        }

        return usuarioRepository.findById(id).map(existente -> {
            existente.setNombre(dto.getNombre());
            existente.setEmail(dto.getEmail());
            existente.setPassword(dto.getPassword());

            return usuarioRepository.save(existente);
        });
    }

    public boolean eliminarUsuario(Long id) {
        log.info("[SERVICE] Eliminando usuario con ID: {}", id);

        if (!usuarioRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el usuario con ID: " + id);
        }

        usuarioRepository.deleteById(id);
        return true;
    }
}