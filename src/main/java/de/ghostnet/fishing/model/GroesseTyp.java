package de.ghostnet.fishing.model;

/**
 * Geschätzte Größe eines Geisternetzes.
 * Der Anzeigetext ({@link #getLabel()}) wird im Frontend verwendet,
 * der Enum-Name in der Datenbank gespeichert ({@code @Enumerated(EnumType.STRING)}).
 */
public enum GroesseTyp {

    KLEIN("Klein (< 5 m\u00b2)"),
    MITTEL("Mittel (5\u201320 m\u00b2)"),
    GROSS("Gro\u00df (20\u2013100 m\u00b2)"),
    SEHR_GROSS("Sehr gro\u00df (> 100 m\u00b2)");

    private final String label;

    GroesseTyp(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
