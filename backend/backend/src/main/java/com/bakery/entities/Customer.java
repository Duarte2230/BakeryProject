package com.bakery.entities;

public class Customer {

    private long id;

    private String name;

    private String email;

    private String contact;

    private int age;

    private int nif;

    private String address;

    public Customer () {}

    public Customer (String name, String email, String contact, int age, int nif, String address) {
        this.name = name;
        this.email = email;
        this.contact = contact;
        this.age = age;
        this.nif = nif;
        this.address = address;

    }

    public long getId() {
    return id;
    }

    public Customer setId(long id) {
    this.id = id;
    return this;
}

public String getName() {
    return name;
}

public Customer setName(String name) {
    this.name = name;
    return this;
}

public String getEmail() {
    return email;
}

public Customer setEmail(String email) {
    this.email = email;
    return this;
}

public String getContact() {
    return contact;
}

public Customer setContact(String contact) {
    this.contact = contact;
    return this;
}

public int getAge() {
    return age;
}

public Customer setAge(int age) {
    this.age = age;
    return this;
}

public int getNif() {
    return nif;
}

public Customer setNif(int nif) {
    this.nif = nif;
    return this;
}

public String getAddress() {
    return address;
}

public Customer setAddress(String address) {
    this.address = address;
    return this;
}
}
