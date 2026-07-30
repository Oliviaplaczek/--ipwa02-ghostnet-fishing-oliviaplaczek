package de.ghostnet.fishing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * Bergende Person (Rescuer). Hat immer einen Namen und eine Telefonnummer und
 * kann gleichzeitig mehrere Geisternetze bergen ({@link OneToMany}).
 * <p>
 * Die Beziehung wird auf der {@link Geisternetz}-Seite über das Feld
 * {@code bergendePerson} gehalten ({@code mappedBy}), daher liegt der
 * Fremdschlüssel in der Tabelle {@code geisternetz}.
 */
@Entity
@Table(name = "bergende_person")
public class BergendePerson extends Person {

    @OneToMany(mappedBy = "bergendePerson")
    private List<Geisternetz> geisternetze = new ArrayList<>();

    public BergendePerson() {
        // von JPA benötigter parameterloser Konstruktor
    }

    public BergendePerson(String name, String telefonnummer) {
        super(name, telefonnummer);
    }

    public List<Geisternetz> getGeisternetze() {
        return geisternetze;
    }

    public void setGeisternetze(List<Geisternetz> geisternetze) {
        this.geisternetze = geisternetze;
    }
}
