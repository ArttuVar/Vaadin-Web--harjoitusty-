package com.example.application.data;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;

@Entity
public class Bookstorecustomers extends AbstractEntity {

    private String firstName;
    private String lastName;
    @Email
    private String email;
    private String phone;
    private boolean reservation;
    private boolean activeburrow;

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public boolean isReservation() {
        return reservation;
    }
    public void setReservation(boolean reservation) {
        this.reservation = reservation;
    }
    public boolean isActiveburrow() {
        return activeburrow;
    }
    public void setActiveburrow(boolean activeburrow) {
        this.activeburrow = activeburrow;
    }

}
