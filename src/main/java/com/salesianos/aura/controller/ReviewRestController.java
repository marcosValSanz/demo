package com.salesianos.aura.controller;

import com.salesianos.aura.model.Review;
import com.salesianos.aura.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewRestController {

    @Autowired
    private ReviewRepository reviewRepo;

    @GetMapping
    public List<Review> getAll() {
        return reviewRepo.findAll();
    }

    @PostMapping
    public Review create(@RequestBody Review review) {
        return reviewRepo.save(review);
    }
}