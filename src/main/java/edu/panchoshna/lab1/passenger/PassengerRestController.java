package edu.panchoshna.lab1.passenger;/*
    @author User
    @project lab1
    @class PassengerRestController
    @version 1.0.0
    @since 30.09.2025 - 16.08 
*/

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/passengers")
@AllArgsConstructor
public class PassengerRestController {
    private final PassengerService service;

    @GetMapping
    public List<Passenger> getPassengers() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Passenger getOnePassenger(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }

    @PostMapping
    public Passenger create(@RequestBody Passenger passenger) {
        return service.create(passenger);
    }

    @PutMapping
    public Passenger update(@RequestBody Passenger passenger) {
        return service.update(passenger);
    }
}
