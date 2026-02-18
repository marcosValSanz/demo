package com.salesianos.aura.service;

import com.salesianos.aura.model.Cliente;
import com.salesianos.aura.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    @Autowired private ClienteRepository repository;

    public List<Cliente> findAll() { return repository.findAll(); }
    public Cliente save(Cliente c) { return repository.save(c); }
    public Cliente findById(Long id) { return repository.findById(id).orElse(null); }
    public void deleteById(Long id) { repository.deleteById(id); }
}