package com.example.creditapplication.repository;

import com.example.creditapplication.model.SolicitudCredito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SolicitudCreditoRepository extends JpaRepository<SolicitudCredito, Long> {

    List<SolicitudCredito> findByNombreNegocioContainingIgnoreCase(String nombreNegocio);

    List<SolicitudCredito> findByCiudadIgnoreCase(String ciudad);

    List<SolicitudCredito> findByEstadoIgnoreCase(String estado);

    @Query("SELECT s FROM SolicitudCredito s ORDER BY s.fechaRegistro DESC")
    List<SolicitudCredito> findAllOrderByFechaRegistroDesc();
}
