package com.salesianos.aura.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.salesianos.aura.model.Cliente;
import com.salesianos.aura.model.Review;
import com.salesianos.aura.repository.ClienteRepository;
import com.salesianos.aura.repository.ReviewRepository;

@Controller
public class InformeController {

    @Autowired
    private ClienteRepository clienteRepo;

    @Autowired
    private ReviewRepository reviewRepo;

    @GetMapping("/informes")
    public String mostrarDashboard(Model model) {
        List<Cliente> clientes = clienteRepo.findAll();
        List<Review> reviews = reviewRepo.findAll();

        long hombres = clientes.stream().filter(c -> "Hombre".equalsIgnoreCase(c.getGenero())).count();
        long mujeres = clientes.stream().filter(c -> "Mujer".equalsIgnoreCase(c.getGenero())).count();
        long otros = clientes.size() - (hombres + mujeres);
        model.addAttribute("generosData", List.of(hombres, mujeres, otros));

        List<Integer> estrellas = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            int finalI = i;
            estrellas.add((int) reviews.stream().filter(r -> r.getValoracion() == finalI).count());
        }
        model.addAttribute("estrellasData", estrellas);

        long f1 = clientes.stream().filter(c -> c.getEdad() <= 15).count();
        long f2 = clientes.stream().filter(c -> c.getEdad() > 15 && c.getEdad() <= 24).count();
        long f3 = clientes.stream().filter(c -> c.getEdad() > 24 && c.getEdad() <= 35).count();
        long f4 = clientes.stream().filter(c -> c.getEdad() > 35).count();
        model.addAttribute("edadesData", List.of(f1, f2, f3, f4));

        long conIntolerancia = clientes.stream().filter(Cliente::isIntolerancia).count();
        long sinIntolerancia = clientes.size() - conIntolerancia;
        model.addAttribute("intoleranciaData", List.of(conIntolerancia, sinIntolerancia));

        return "informes/dashboard";
    }
}