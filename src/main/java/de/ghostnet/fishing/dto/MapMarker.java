package de.ghostnet.fishing.dto;

import de.ghostnet.fishing.model.Geisternetz;

/**
 * Schlankes Übergabeobjekt für die Weltkarte (User Story 5).
 * Wird von Thymeleaf per JavaScript-Inlining als JSON in die Startseite
 * geschrieben, ohne die JPA-Entität (mit Lazy-Beziehungen) preiszugeben.
 */
public record MapMarker(double lat, double lng, String status, String groesse, String berger) {

    public static MapMarker vonGeisternetz(Geisternetz netz) {
        String berger = netz.getBergendePerson() != null ? netz.getBergendePerson().getName() : null;
        return new MapMarker(
                netz.getLatitude(),
                netz.getLongitude(),
                netz.getStatus().getLabel(),
                netz.getGroesse().getLabel(),
                berger);
    }
}
