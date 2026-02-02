package com.javaricci.GoogleMapsSpringBoot.Controller;

import com.javaricci.GoogleMapsSpringBoot.Model.GoogleMaps;
import com.javaricci.GoogleMapsSpringBoot.Service.GoogleMapsService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/googlemaps")
public class GoogleMapsController {

    private final GoogleMapsService service;

    public GoogleMapsController(GoogleMapsService service) {
        this.service = service;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("googleMapsList", service.listar());
        return "index";
    }

    @GetMapping("/new")
    public String novo(Model model) {
        model.addAttribute("googleMaps", new GoogleMaps());
        return "form";
    }

    /*
    @PostMapping("/save")
    public String salvar(GoogleMaps googleMaps) {
        service.salvar(googleMaps);
        return "redirect:/googlemaps";
    }
    */
    @PostMapping("/save")
    public String salvar(GoogleMaps googleMaps) {
        service.salvar(googleMaps);
        return "redirect:/googlemaps";
    }


    @GetMapping("/edit/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("googleMaps", service.buscarPorId(id));
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String deletar(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/googlemaps";
    }
}
