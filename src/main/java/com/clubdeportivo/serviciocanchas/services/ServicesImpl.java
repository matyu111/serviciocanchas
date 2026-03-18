package com.clubdeportivo.serviciocanchas.services;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clubdeportivo.serviciocanchas.client.ReservaClient;
import com.clubdeportivo.serviciocanchas.dto.ReservaDTO;
import com.clubdeportivo.serviciocanchas.model.Cancha;
import com.clubdeportivo.serviciocanchas.repository.CanchaRepository;

@Service
public class ServicesImpl implements CanchaServices {

    @Autowired
    private CanchaRepository canchaRepository;

    @Autowired
    private ReservaClient reservaClient;

    @Override
    public List<Cancha> listarCanchas() {
        return canchaRepository.findAll();
    }

    @Override
    public Cancha crearCancha(Cancha cancha) {
        return canchaRepository.save(cancha);
    }

    @Override
    public Cancha buscarCancha(Long id) {
        return canchaRepository.findById(id).orElse(null);
    }

    @Override
    public List<ReservaDTO> listarReservasPorCancha(Long canchaId) {
        try {
            return reservaClient.obtenerReservasPorCancha(canchaId);
        } catch (Exception ex) {
            return Collections.emptyList();
        }
    }

}
