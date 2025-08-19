package com.banque.web_mvc.Controller;

import com.banque.web_mvc.entities.Client;
import com.banque.web_mvc.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller for managing clients in the facturation system.
 * Handles CRUD operations for clients through both REST API and web pages.
 */
@RestController
@RequestMapping("/clients")
public class ClientControllerOld {

    @Autowired
    private ClientService clientService;

    /**
     * Returns a list of all clients as JSON (REST API endpoint)
     * @return List of all clients
     */
    @GetMapping(produces = "application/json")
    @ResponseBody
    public List<Client> getAllClients() {
        return clientService.getAllClients();
    }

    /**
     * Displays a web page with a list of all clients
     * @param model Model to pass data to the view
     * @return View name for the clients page
     */
    @GetMapping(produces = "text/html")
    public String getAllClientsPage(Model model) {
        model.addAttribute("clients", clientService.getAllClients());
        return "clients"; // This will resolve to clients.html template
    }

    /**
     * Creates a new client
     * @param client Client object to create
     * @return Created client
     */
    @PostMapping
    @ResponseBody
    public Client createClient(@RequestBody Client client) {
        return clientService.createClient(client);
    }

    /**
     * Gets a specific client by ID
     * @param id Client ID
     * @return Client if found, 404 if not found
     */
    @GetMapping("/{id}")
    @ResponseBody
    public Client getClient(@PathVariable Long id) {
        Optional<Client> client = clientService.getClient(id);
        if (client.isPresent()) {
            return client.get();
        } else {
            throw new RuntimeException("Client not found with id: " + id);
        }
    }
}
