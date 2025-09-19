package com.example.creditapplication.data;

import com.example.creditapplication.model.SolicitudCredito;
import com.example.creditapplication.repository.SolicitudCreditoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private SolicitudCreditoRepository solicitudCreditoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo agregar datos de ejemplo si la base de datos está vacía
        if (solicitudCreditoRepository.count() == 0) {
            crearSolicitudesEjemplo();
        }
    }

    private void crearSolicitudesEjemplo() {
        // Solicitud ejemplo 1
        SolicitudCredito solicitud1 = new SolicitudCredito();
        solicitud1.setNombreCompleto("Ana García López");
        solicitud1.setCargo("Gerente General");
        solicitud1.setNombreNegocio("Panadería El Buen Sabor S.A.");
        solicitud1.setNumeroIdentificacionTributaria("1234567890123");
        solicitud1.setDireccion("Av. Principal 123, Col. Centro");
        solicitud1.setCiudad("Ciudad de México");
        solicitud1.setEstado("CDMX");
        solicitud1.setCodigoPostal("01000");
        solicitud1.setTipoNegocio("Panadería y Repostería");
        solicitud1.setFormaLegal("Sociedad Anónima");
        solicitud1.setTelefono("555-0123");
        solicitud1.setInicioActividad(LocalDate.of(2020, 3, 15));

        // Solicitud ejemplo 2
        SolicitudCredito solicitud2 = new SolicitudCredito();
        solicitud2.setNombreCompleto("Carlos Rodríguez Mendoza");
        solicitud2.setCargo("Director Comercial");
        solicitud2.setNombreNegocio("Distribuidora Norte S.R.L.");
        solicitud2.setNumeroIdentificacionTributaria("9876543210987");
        solicitud2.setDireccion("Calle Comercio 456, Zona Industrial");
        solicitud2.setCiudad("Guadalajara");
        solicitud2.setEstado("Jalisco");
        solicitud2.setCodigoPostal("44100");
        solicitud2.setTipoNegocio("Distribución de productos alimenticios");
        solicitud2.setFormaLegal("Sociedad de Responsabilidad Limitada");
        solicitud2.setTelefono("333-4567");
        solicitud2.setInicioActividad(LocalDate.of(2018, 7, 20));

        // Solicitud ejemplo 3
        SolicitudCredito solicitud3 = new SolicitudCredito();
        solicitud3.setNombreCompleto("María Elena Jiménez");
        solicitud3.setCargo("Propietaria");
        solicitud3.setNombreNegocio("Boutique Fashion Style");
        solicitud3.setNumeroIdentificacionTributaria("5555666677778");
        solicitud3.setDireccion("Plaza Santa Fe, Local 205");
        solicitud3.setCiudad("Monterrey");
        solicitud3.setEstado("Nuevo León");
        solicitud3.setCodigoPostal("64000");
        solicitud3.setTipoNegocio("Venta de ropa y accesorios");
        solicitud3.setFormaLegal("Empresa Individual");
        solicitud3.setTelefono("818-9012");
        solicitud3.setInicioActividad(LocalDate.of(2019, 11, 1));

        // Guardar las solicitudes de ejemplo
        solicitudCreditoRepository.save(solicitud1);
        solicitudCreditoRepository.save(solicitud2);
        solicitudCreditoRepository.save(solicitud3);

        System.out.println("✅ Se han creado " + solicitudCreditoRepository.count() + " solicitudes de ejemplo.");
    }
}
