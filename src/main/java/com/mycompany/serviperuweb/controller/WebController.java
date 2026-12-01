package com.mycompany.serviperuweb.controller;

import com.mycompany.serviperuweb.model.SolicitudForm;
import com.mycompany.serviperuweb.service.CatalogoService;
import com.mycompany.serviperuweb.service.SolicitudService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {

    private final CatalogoService catalogoService;
    private final SolicitudService solicitudService;

    public WebController(CatalogoService catalogoService, SolicitudService solicitudService) {
        this.catalogoService = catalogoService;
        this.solicitudService = solicitudService;
    }
    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/tecnicos")
    public String tecnicos(Model model) {
        model.addAttribute("tecnicos", catalogoService.listarTecnicos());
        return "tecnicos";
    }

    @GetMapping("/tarifas")
    public String tarifas(Model model) {
        model.addAttribute("tarifas", catalogoService.listarTarifas());
        return "tarifas";
    }

    @GetMapping("/solicitud")
    public String solicitud(Model model) {
        model.addAttribute("solicitudForm", new SolicitudForm());
        model.addAttribute("hoy", LocalDate.now());
        return "solicitud";
    }

    @PostMapping("/solicitud")
    public String registrarSolicitud(
            @Valid @ModelAttribute("solicitudForm") SolicitudForm solicitudForm,
            BindingResult errores,
            Model model) {

        model.addAttribute("hoy", LocalDate.now());

        if (errores.hasErrors()) {
            return "solicitud";
        }

        solicitudService.registrar(solicitudForm);
        model.addAttribute("solicitudConfirmada", solicitudForm);
        model.addAttribute("mensaje", "Solicitud registrada correctamente. Un especialista se comunicará a la brevedad.");
        model.addAttribute("cantidadSolicitudes", solicitudService.cantidadRegistrada());
        model.addAttribute("mostrarModalConfirmacion", true);
        model.addAttribute("solicitudForm", new SolicitudForm());
        return "solicitud";
    }

    @GetMapping("/admin/solicitudes")
    public String listarSolicitudesAdmin(Model model) {
        model.addAttribute("titulo", "Gestión de Solicitudes - ServiPerú");
        model.addAttribute("solicitudes", solicitudService.listarTodas());
        return "admin-solicitudes"; // Nombre del nuevo HTML
    }
    @PostMapping("/admin/solicitudes/actualizar-estado")
    public String cambiarEstadoSolicitud(@RequestParam("id") Long id, @RequestParam("estado") String estado) {
        solicitudService.actualizarEstado(id, estado);
        return "redirect:/admin/solicitudes";
    }
    @PostMapping("/admin/solicitudes/eliminar/{id}")
    public String eliminarSolicitud(@PathVariable("id") Long id) {
        solicitudService.eliminarPorId(id);
        return "redirect:/admin/solicitudes";
    }
}
