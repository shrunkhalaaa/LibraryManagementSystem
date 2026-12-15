package com.library.repository;

import com.library.entity.Reservation;
import java.util.ArrayList;
import java.util.List;

public class ReservationRepository {

    private List<Reservation> reservations = new ArrayList<>();

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public List<Reservation> getAllReservations() {
        return reservations;
    }

    public Reservation findReservationById(int reservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId() == reservationId) {
                return reservation;
            }
        }

        return null;
    }

    public void removeReservation(Reservation reservation) {
        reservations.remove(reservation);
    }
}
