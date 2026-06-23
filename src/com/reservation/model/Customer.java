package com.reservation.model;

public class Customer extends Person {
    private String email;

    public Customer(String name, int age, String gender, String phone, String email) {
        super(name, age, gender, phone);
        this.email = email;
    }

    @Override
    public String getRole() {
        return "Customer";
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return getName() + " (" + getRole() + ")";
    }
}
