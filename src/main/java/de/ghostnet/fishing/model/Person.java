package de.ghostnet.fishing.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

/**
 * Abstrakte Basisklasse für natürliche Personen.
 * <p>
 * Vererbungsstrategie {@link InheritanceType#JOINED}: Die gemeinsamen Felder
 * liegen in der Tabelle {@code person}, jede Unterklasse erhält eine eigene
 * Tabelle ({@code meldende_person}, {@code bergende_person}), die per
 * Fremdschlüssel mit der Basistabelle verbunden ist. Das normalisierte Schema
 * bildet die Klassenhierarchie 1:1 im ER-Diagramm ab.
 * <p>
 * {@code name} und {@code telefonnummer} sind absichtlich nullable, da eine
 * {@link MeldendePerson} anonym melden darf.
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "person")
public abstract class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 120)
    private String name;

    @Column(length = 40)
    private String telefonnummer;

    protected Person() {
        // von JPA benötigter parameterloser Konstruktor
    }

    protected Person(String name, String telefonnummer) {
        this.name = name;
        this.telefonnummer = telefonnummer;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }

    public void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
    }
}
