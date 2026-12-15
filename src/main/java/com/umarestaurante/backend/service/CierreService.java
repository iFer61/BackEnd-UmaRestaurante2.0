package com.umarestaurante.backend.service;

import com.umarestaurante.backend.models.cierre;
import com.umarestaurante.backend.repository.CierreRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class CierreService {

    private final CierreRepository cierreRepository;

    public CierreService(CierreRepository cierreRepository) {
        this.cierreRepository = cierreRepository;
    }

    public List<cierre> listarTodos() {
        return cierreRepository.findAll();
    }

    public Optional<cierre> buscarPorId(Long id) {
        return cierreRepository.findById(id);
    }

    public cierre registrarCierre(cierre item) {
        BigDecimal brutas = item.getTotalVentasBrutas() != null
                ? item.getTotalVentasBrutas() : BigDecimal.ZERO;
        BigDecimal descuentos = item.getTotalDescuentosCeroDesperdicio() != null
                ? item.getTotalDescuentosCeroDesperdicio() : BigDecimal.ZERO;

        item.setTotalVentasBrutas(brutas);
        item.setTotalDescuentosCeroDesperdicio(descuentos);
        item.setTotalNetoLiquidado(brutas.subtract(descuentos));

        if (item.getEstado() == null || item.getEstado().isBlank()) {
            item.setEstado("CERRADA");
        }
        return cierreRepository.save(item);
    }

    public void eliminar(Long id) {
        cierreRepository.deleteById(id);
    }
}