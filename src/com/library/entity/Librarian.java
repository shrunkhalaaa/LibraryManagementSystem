package com.library.entity;

public class Librarian extends Person {

    private int librarianId;

    public Librarian(int librarianId, String name, String email) {
        super(name, email);
        this.librarianId = librarianId;
    }

    public int getLibrarianId() {
        return librarianId;
    }

}

