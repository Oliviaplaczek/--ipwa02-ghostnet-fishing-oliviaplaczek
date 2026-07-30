package de.ghostnet.fishing.model;

import jakarta.persistence.*;

/**
 * Ein im Meer treibendes, herrenloses Fischernetz.
 * <p>
 * Beziehungen:
 * <ul>
 *   <li>{@code bergendePerson} – die (max. eine) für die Bergung zuständige Person
 *       ({@link ManyToOne}; mehrere Netze können derselben Person zugeordnet sein).</li>
 *   <li>{@code melder} – die Person, die das Netz gemeldet hat (optional, ggf. anonym).</li>
 * </ul>
 */
@Entity
@Table(name = "geisternetz")
public class Geisternetz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private GroesseTyp groesse;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusTyp status = StatusTyp.GEMELDET;

    @ManyToOne
    @JoinColumn(name = "bergende_person_id")
    private BergendePerson bergendePerson;

    @ManyToOne
    @JoinColumn(name = "melder_id")
    private MeldendePerson melder;

    public Geisternetz() {
        // von JPA benötigter parameterloser Konstruktor
    }

    public Geisternetz(double latitude, double longitude, GroesseTyp groesse) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.groesse = groesse;
        this.status = StatusTyp.GEMELDET;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public GroesseTyp getGroesse() {
        return groesse;
    }

    public void setGroesse(GroesseTyp groesse) {
        this.groesse = groesse;
    }

    public StatusTyp getStatus() {
        return status;
    }

    public void setStatus(StatusTyp status) {
        this.status = status;
    }

    public BergendePerson getBergendePerson() {
        return bergendePerson;
    }

    public void setBergendePerson(BergendePerson bergendePerson) {
        this.bergendePerson = bergendePerson;
    }

    public MeldendePerson getMelder() {
        return melder;
    }

    public void setMelder(MeldendePerson melder) {
        this.melder = melder;
    }
}
