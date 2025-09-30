package edu.panchoshna.lab1.passenger;/*
    @author User
    @project lab1
    @class PassengerService
    @version 1.0.0
    @since 30.09.2025 - 16.09 
*/

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class PassengerService {
    private final PassengerRepository repository;

    @PostConstruct
    void init() {
        List<Passenger> passengers = new ArrayList<>();
        passengers.add(new Passenger("1", "Nastia", "Panchoshna", "AB123456", "nastia.panch@gmail.com", "+380501234567"));
        passengers.add(new Passenger("2", "Dasha", "Litvyniuk", "CD789012", "dasha.lytv@gmail.com", "+380502345678"));
        passengers.add(new Passenger("3", "Vitalina", "Korchova", "EF345678", "vita.kor@gmail.com", "+380503456789"));
        repository.saveAll(passengers);
    }

    public List<Passenger> getAll() {
        return repository.findAll();
    }

    public Passenger getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Passenger create(Passenger passenger) {
        return repository.save(passenger);
    }

    public Passenger update(Passenger passenger) {
        return repository.save(passenger);
    }
}

