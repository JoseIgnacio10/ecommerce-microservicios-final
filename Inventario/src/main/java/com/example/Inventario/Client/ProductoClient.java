package com.example.Inventario.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "producto-client-inventario", url = "http://localhost:8081")
public interface ProductoClient {

    @GetMapping("/api/productos/{id}")
    Object obtenerProductoPorId(@PathVariable("id") Long id);

}