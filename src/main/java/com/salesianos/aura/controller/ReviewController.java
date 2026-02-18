package com.salesianos.aura.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.salesianos.aura.model.Review;
import com.salesianos.aura.repository.ClienteRepository;
import com.salesianos.aura.repository.ReviewRepository;
import com.salesianos.aura.service.ClienteService;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired private ReviewRepository reviewRepo;
    @Autowired private ClienteRepository clienteRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaReviews", reviewRepo.findAll());
        return "reviews/listado";
    }

    @GetMapping("/nueva")
    public String nuevaReview(Model model) {
        model.addAttribute("review", new Review());
        model.addAttribute("listaClientes", clienteRepo.findAll());
        return "reviews/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("review", reviewRepo.findById(id).orElse(null));
        model.addAttribute("listaClientes", clienteRepo.findAll());
        return "reviews/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Review review) {
        reviewRepo.save(review);
        return "redirect:/reviews";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        reviewRepo.deleteById(id);
        return "redirect:/reviews";
    }
}