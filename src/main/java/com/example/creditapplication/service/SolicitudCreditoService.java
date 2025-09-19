package com.example.creditapplication.service;

import com.example.creditapplication.model.SolicitudCredito;
import com.example.creditapplication.repository.SolicitudCreditoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SolicitudCreditoService {

    @Autowired
    private SolicitudCreditoRepository solicitudCreditoRepository;

    public SolicitudCredito guardarSolicitud(SolicitudCredito solicitud) {
        return solicitudCreditoRepository.save(solicitud);
    }

    public List<SolicitudCredito> obtenerTodasLasSolicitudes() {
        return solicitudCreditoRepository.findAllOrderByFechaRegistroDesc();
    }

    public Optional<SolicitudCredito> obtenerSolicitudPorId(Long id) {
        return solicitudCreditoRepository.findById(id);
    }

    public List<SolicitudCredito> buscarPorNombreNegocio(String nombreNegocio) {
        return solicitudCreditoRepository.findByNombreNegocioContainingIgnoreCase(nombreNegocio);
    }

    public List<SolicitudCredito> buscarPorCiudad(String ciudad) {
        return solicitudCreditoRepository.findByCiudadIgnoreCase(ciudad);
    }

    public List<SolicitudCredito> buscarPorEstado(String estado) {
        return solicitudCreditoRepository.findByEstadoIgnoreCase(estado);
    }

    public void eliminarSolicitud(Long id) {
        solicitudCreditoRepository.deleteById(id);
    }

    public long contarSolicitudes() {
        return solicitudCreditoRepository.count();
    }
}
