package edu.panchoshna.lab1.passenger;/*
    @author User
    @project lab1
    @class PassengerRepository
    @version 1.0.0
    @since 30.09.2025 - 16.07 
*/

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PassengerRepository extends MongoRepository<Passenger, String> {
}

