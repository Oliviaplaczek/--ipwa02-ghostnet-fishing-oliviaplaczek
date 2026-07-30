package de.ghostnet.fishing.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Formular-Objekt für User Story 2 (Bergung eintragen).
 * Eine bergende Person ist nie anonym, daher sind Name und Telefonnummer Pflicht.
 */
public class BergungForm {

    @NotBlank(message = "Name ist erforderlich.")
    private String name;

    @NotBlank(message = "Telefonnummer ist erforderlich (für Rückfragen).")
    private String telefonnummer;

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
