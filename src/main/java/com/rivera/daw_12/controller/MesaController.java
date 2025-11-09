package com.rivera.daw_12.controller;

import com.rivera.daw_12.entity.Mesa;
import com.rivera.daw_12.service.MesaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService mesaService;

    // Listar mesas
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("mesas", mesaService.listarTodas());
        model.addAttribute("disponibles", mesaService.listarDisponibles());
        model.addAttribute("ocupadas", mesaService.listarPorEstado(Mesa.OCUPADA));
        return "mesas/lista";
    }

    // Mostrar formulario de nueva mesa
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("mesa", new Mesa());
        return "mesas/formulario";
    }

    // Guardar nueva mesa
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Mesa mesa,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "mesas/formulario";
        }

        try {
            mesaService.guardar(mesa);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa registrada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "danger");
        }

        return "redirect:/mesas";
    }

    // Mostrar formulario de edición
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model,
                                          RedirectAttributes redirectAttributes) {
        try {
            Mesa mesa = mesaService.obtenerPorId(id);
            model.addAttribute("mesa", mesa);
            return "mesas/formulario";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "danger");
            return "redirect:/mesas";
        }
    }

    // Actualizar mesa
    @PostMapping("/actualizar/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute Mesa mesa,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            mesa.setIdMesa(id);
            return "mesas/formulario";
        }

        try {
            mesaService.actualizar(id, mesa);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa actualizada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "danger");
        }

        return "redirect:/mesas";
    }

    // Ocupar mesa
    @GetMapping("/ocupar/{id}")
    public String ocupar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mesaService.ocuparMesa(id);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa ocupada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "danger");
        }

        return "redirect:/mesas";
    }

    // Liberar mesa
    @GetMapping("/liberar/{id}")
    public String liberar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mesaService.liberarMesa(id);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa liberada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "danger");
        }

        return "redirect:/mesas";
    }

    // Eliminar mesa
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mesaService.eliminar(id);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa eliminada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "danger");
        }

        return "redirect:/mesas";
    }
}