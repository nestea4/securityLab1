package edu.panchoshna.lab1.passenger;/*
    @author User
    @project lab1
    @class Passenger
    @version 1.0.0
    @since 30.09.2025 - 15.56 
*/

import lombok.*;
import org.springframework.data.annotation.Id;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Passenger {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String passportNumber;
    private String email;
    private String phoneNumber;

    public Passenger(String firstName, String lastName, String passportNumber, String email, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.passportNumber = passportNumber;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Passenger passenger)) return false;
        return getId().equals(passenger.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}
