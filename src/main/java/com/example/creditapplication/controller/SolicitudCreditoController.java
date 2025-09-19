package com.example.creditapplication.controller;

import com.example.creditapplication.model.SolicitudCredito;
import com.example.creditapplication.service.SolicitudCreditoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/")
public class SolicitudCreditoController {

    @Autowired
    private SolicitudCreditoService solicitudCreditoService;

    @GetMapping("/")
    public String mostrarFormulario(Model model) {
        model.addAttribute("solicitud", new SolicitudCredito());
        return "formulario";
    }

    @PostMapping("/procesar")
    public String procesarSolicitud(@Valid @ModelAttribute("solicitud") SolicitudCredito solicitud,
                                   BindingResult bindingResult,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("solicitud", solicitud);
            return "formulario";
        }

        try {
            solicitudCreditoService.guardarSolicitud(solicitud);
            redirectAttributes.addFlashAttribute("mensaje", "¡Solicitud registrada exitosamente!");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
            return "redirect:/";
        } catch (Exception e) {
            model.addAttribute("mensaje", "Error al procesar la solicitud: " + e.getMessage());
            model.addAttribute("tipoMensaje", "error");
            model.addAttribute("solicitud", solicitud);
            return "formulario";
        }
    }

    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        List<SolicitudCredito> solicitudes = solicitudCreditoService.obtenerTodasLasSolicitudes();
        model.addAttribute("solicitudes", solicitudes);
        model.addAttribute("totalSolicitudes", solicitudes.size());
        return "lista";
    }

    @GetMapping("/detalle/{id}")
    public String mostrarDetalle(@PathVariable("id") Long id, Model model) {
        return solicitudCreditoService.obtenerSolicitudPorId(id)
                .map(solicitud -> {
                    model.addAttribute("solicitud", solicitud);
                    return "detalle";
                })
                .orElse("redirect:/lista");
    }

    @GetMapping("/buscar")
    public String buscarSolicitudes(@RequestParam(value = "criterio", required = false) String criterio,
                                   @RequestParam(value = "valor", required = false) String valor,
                                   Model model) {
        List<SolicitudCredito> solicitudes;

        if (criterio != null && valor != null && !valor.trim().isEmpty()) {
            switch (criterio) {
                case "nombre":
                    solicitudes = solicitudCreditoService.buscarPorNombreNegocio(valor);
                    break;
                case "ciudad":
                    solicitudes = solicitudCreditoService.buscarPorCiudad(valor);
                    break;
                case "estado":
                    solicitudes = solicitudCreditoService.buscarPorEstado(valor);
                    break;
                default:
                    solicitudes = solicitudCreditoService.obtenerTodasLasSolicitudes();
            }
            model.addAttribute("criterioBusqueda", criterio);
            model.addAttribute("valorBusqueda", valor);
        } else {
            solicitudes = solicitudCreditoService.obtenerTodasLasSolicitudes();
        }

        model.addAttribute("solicitudes", solicitudes);
        model.addAttribute("totalSolicitudes", solicitudes.size());
        return "lista";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarSolicitud(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        try {
            solicitudCreditoService.eliminarSolicitud(id);
            redirectAttributes.addFlashAttribute("mensaje", "Solicitud eliminada exitosamente");
            redirectAttributes.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar la solicitud: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipoMensaje", "error");
        }
        return "redirect:/lista";
    }
}
