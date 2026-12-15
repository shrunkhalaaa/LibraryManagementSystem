package com.library.entity;

public class Patron extends Person {
        private int patronId;
        private String phoneNumber;

    public Patron(int patronId, String name, String email, String phoneNumber) {
        super(name, email);
        this.patronId = patronId;
        this.phoneNumber = phoneNumber;
    }

    public int getPatronId() {
        return patronId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}


