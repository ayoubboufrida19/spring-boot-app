package com.banque.web_mvc.service;

import com.banque.web_mvc.entities.Client;
import com.banque.web_mvc.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


@Component
public class ClientService {
    
    @Autowired
    private ClientRepository clientRepository;

    
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    
    public Client createClient(Client client) {
        client.setDateCreation(LocalDate.now());
        return clientRepository.save(client);
    }

    /**
     * Retrieves a client by its ID.
     * @param id The ID of the client to retrieve
     * @return Optional containing the client if found, empty otherwise
     */
    public Optional<Client> getClient(Long id) {
        return clientRepository.findById(id);
    }
}
