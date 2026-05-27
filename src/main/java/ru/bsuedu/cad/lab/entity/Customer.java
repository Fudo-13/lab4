package ru.bsuedu.cad.lab.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @Column(name = "customer_id")
    private Integer customerId;

    private String name;
    private String email;
    private String phone;
    private String address;

    public Customer() {}

    public Customer(Integer customerId, String name, String email, String phone, String address) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}