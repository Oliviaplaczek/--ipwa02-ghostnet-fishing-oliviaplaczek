package de.ghostnet.fishing.model;

/**
 * Lebenszyklus-Status eines Geisternetzes.
 * <p>
 * Erlaubte Status-Übergänge (siehe {@code GeisternetzService}):
 * <pre>
 *   GEMELDET ──▶ BERGUNG_BEVORSTEHEND ──▶ GEBORGEN
 * </pre>
 * VERSCHOLLEN gehört zum fachlichen Modell, wird in diesem Prototyp aber
 * über keine der fünf umgesetzten User Stories gesetzt.
 */
public enum StatusTyp {

    GEMELDET("Gemeldet", "bg-warning text-dark"),
    BERGUNG_BEVORSTEHEND("Bergung bevorstehend", "bg-info text-dark"),
    GEBORGEN("Geborgen", "bg-success"),
    VERSCHOLLEN("Verschollen", "bg-secondary");

    private final String label;
    private final String badgeClass;

    StatusTyp(String label, String badgeClass) {
        this.label = label;
        this.badgeClass = badgeClass;
    }

    public String getLabel() {
        return label;
    }

    /** CSS-Klasse für das Bootstrap-Badge im Frontend. */
    public String getBadgeClass() {
        return badgeClass;
    }
}
