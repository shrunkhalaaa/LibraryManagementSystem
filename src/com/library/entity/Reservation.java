package com.library.entity;

import java.time.LocalDate;

public class Reservation {

    private int reservationId;
    private Book book;
    private Patron patron;
    private LocalDate reservationDate;
    private boolean active;

    public Reservation(int reservationId, Book book,
                       Patron patron, LocalDate reservationDate) {

        this.reservationId = reservationId;
        this.book = book;
        this.patron = patron;
        this.reservationDate = reservationDate;
        this.active = true;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}