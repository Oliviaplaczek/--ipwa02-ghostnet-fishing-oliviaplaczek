package de.ghostnet.fishing.dto;

import de.ghostnet.fishing.model.GroesseTyp;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

/**
 * Formular-Objekt für User Story 1 (Geisternetz melden).
 * <p>
 * Die geografischen Grenzen und Pflichtfelder werden per Bean Validation
 * geprüft. Die <em>bedingte</em> Namenspflicht (nur wenn nicht anonym) lässt
 * sich nicht sinnvoll über eine einzelne Annotation abbilden und wird daher
 * zusätzlich im Controller geprüft.
 */
public class NetzMeldenForm {

    @NotNull(message = "Breitengrad ist erforderlich.")
    @DecimalMin(value = "-90.0", message = "Breitengrad muss zwischen -90 und 90 liegen.")
    @DecimalMax(value = "90.0", message = "Breitengrad muss zwischen -90 und 90 liegen.")
    private Double latitude;

    @NotNull(message = "Längengrad ist erforderlich.")
    @DecimalMin(value = "-180.0", message = "Längengrad muss zwischen -180 und 180 liegen.")
    @DecimalMax(value = "180.0", message = "Längengrad muss zwischen -180 und 180 liegen.")
    private Double longitude;

    @NotNull(message = "Bitte eine geschätzte Größe wählen.")
    private GroesseTyp groesse;

    private boolean anonym;

    private String name;

    private String telefonnummer;

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public GroesseTyp getGroesse() {
        return groesse;
    }

    public void setGroesse(GroesseTyp groesse) {
        this.groesse = groesse;
    }

    public boolean isAnonym() {
        return anonym;
    }

    public void setAnonym(boolean anonym) {
        this.anonym = anonym;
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
