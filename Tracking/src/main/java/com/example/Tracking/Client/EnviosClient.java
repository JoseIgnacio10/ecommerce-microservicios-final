package com.example.Tracking.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "envios-client-tracking", url = "http://localhost:8091")
public interface EnviosClient {

    @GetMapping("/api/envios/{id}")
    Object obtenerEnvioPorId(@PathVariable("id") Long id);

}