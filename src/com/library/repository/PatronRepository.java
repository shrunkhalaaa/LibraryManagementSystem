package com.library.repository;
import com.library.entity.Patron;
import java.util.ArrayList;
import java.util.List;

public class PatronRepository {

    private List<Patron> patrons = new ArrayList<>();

    public void addPatron(Patron patron) {
        patrons.add(patron);
    }

    public List<Patron> getAllPatrons() {
        return patrons;
    }

    public Patron findPatronById(int patronId) {
        for (Patron patron : patrons) {
            if (patron.getPatronId() == patronId) {
                return patron;
            }
        }
        return null;
    }

    public void removePatron(Patron patron) {
        patrons.remove(patron);
    }
}
