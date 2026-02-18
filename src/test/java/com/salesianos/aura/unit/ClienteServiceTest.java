package com.salesianos.aura.unit;

import com.salesianos.aura.model.Cliente;
import com.salesianos.aura.repository.ClienteRepository;
import com.salesianos.aura.service.ClienteService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock private ClienteRepository repository;
    @InjectMocks private ClienteService service;

    @Test
    void testFindAll_DebeRetornarLista() {
        when(repository.findAll()).thenReturn(List.of(new Cliente(), new Cliente()));
        assertEquals(2, service.findAll().size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testSave_DebeLlamarAlRepositorio() {
        Cliente c = new Cliente(null, "Test", 20, "Hombre", false, "");
        service.save(c);
        verify(repository).save(c);
    }
}