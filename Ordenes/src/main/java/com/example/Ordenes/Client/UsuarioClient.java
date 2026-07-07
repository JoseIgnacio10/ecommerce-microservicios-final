package com.example.Ordenes.Client;

import com.example.Ordenes.Dto.UsuarioJsonDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "usuario-client-ordenes", url = "http://localhost:8084")
public interface UsuarioClient {

    @GetMapping("/api/usuarios/{id}")
    UsuarioJsonDto obtenerUsuarioPorId(@PathVariable("id") Long id);

}