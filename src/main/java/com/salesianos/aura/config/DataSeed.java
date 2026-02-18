package com.salesianos.aura.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.salesianos.aura.model.Cliente;
import com.salesianos.aura.model.Review;
import com.salesianos.aura.repository.ClienteRepository;
import com.salesianos.aura.repository.ReviewRepository;

@Configuration
public class DataSeed {
    @Bean
    CommandLineRunner initData(ClienteRepository cRepo, ReviewRepository rRepo) {
        return args -> {
            Cliente c1 = new Cliente(null, "Juan Pérez", 20, "Hombre", false, "");
            Cliente c2 = new Cliente(null, "Ana López", 30, "Mujer", true, "Gluten");
            cRepo.saveAll(List.of(c1, c2));

            rRepo.save(new Review(null, "Excelente servicio", 5, c1));
            rRepo.save(new Review(null, "Comida un poco fría", 3, c2));
        };
    }
}