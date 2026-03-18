package com.clubdeportivo.serviciocanchas.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.clubdeportivo.serviciocanchas.dto.ReservaDTO;

@FeignClient(name = "servicioreservas", url = "${reservas-service.url}")
public interface ReservaClient {

    @GetMapping("/api/reservas/cancha/{canchaId}")
    List<ReservaDTO> obtenerReservasPorCancha(@PathVariable Long canchaId);
}
