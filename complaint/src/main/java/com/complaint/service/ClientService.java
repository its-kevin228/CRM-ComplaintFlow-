package com.complaint.service;

import com.complaint.model.Client;
import com.complaint.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Optional<Client> getClientById(String id) {
        return clientRepository.findById(id);
    }

    public List<Client> searchClientsByNom(String nom) {
        return clientRepository.findByNomContainingIgnoreCase(nom);
    }

    public List<Client> getClientsByType(String typeClient) {
        return clientRepository.findByTypeClient(typeClient);
    }

    public Client createClient(Client client) {
        client.setDateCreation(LocalDateTime.now());
        return clientRepository.save(client);
    }

    public Client updateClient(String id, Client clientDetails) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé avec l'id: " + id));

        client.setNom(clientDetails.getNom());
        client.setContact(clientDetails.getContact());
        client.setEmail(clientDetails.getEmail());
        client.setTypeClient(clientDetails.getTypeClient());

        return clientRepository.save(client);
    }

    public void deleteClient(String id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client non trouvé avec l'id: " + id);
        }
        clientRepository.deleteById(id);
    }
}
