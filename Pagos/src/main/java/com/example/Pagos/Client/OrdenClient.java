package com.example.Pagos.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "orden-client-pagos", url = "http://localhost:8083")
public interface OrdenClient {

    @GetMapping("/api/ordenes/{id}")
    Object obtenerOrdenPorId(@PathVariable("id") Long id);

}