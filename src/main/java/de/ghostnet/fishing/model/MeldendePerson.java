package de.ghostnet.fishing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Meldende Person (Reporter). Darf anonym bleiben – in diesem Fall werden
 * {@code name} und {@code telefonnummer} bewusst nicht befüllt.
 */
@Entity
@Table(name = "meldende_person")
public class MeldendePerson extends Person {

    private boolean anonym;

    public MeldendePerson() {
        // von JPA benötigter parameterloser Konstruktor
    }

    public MeldendePerson(String name, String telefonnummer, boolean anonym) {
        // Bei anonymer Meldung werden keine personenbezogenen Daten gespeichert.
        super(anonym ? null : name, anonym ? null : telefonnummer);
        this.anonym = anonym;
    }

    public boolean isAnonym() {
        return anonym;
    }

    public void setAnonym(boolean anonym) {
        this.anonym = anonym;
    }
}
