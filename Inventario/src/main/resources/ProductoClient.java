package com.example.Inventario.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Apunta al nombre de tu servicio en singular
@FeignClient(name = "servicio-producto", url = "http://localhost:8083")
public interface ProductoClient {

    @GetMapping("/api/producto/{id}")
    Object verificarProducto(@PathVariable("id") Long id);
}