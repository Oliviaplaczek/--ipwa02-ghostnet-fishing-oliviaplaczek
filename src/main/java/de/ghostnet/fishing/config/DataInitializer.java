package de.ghostnet.fishing.config;

import de.ghostnet.fishing.model.BergendePerson;
import de.ghostnet.fishing.model.Geisternetz;
import de.ghostnet.fishing.model.GroesseTyp;
import de.ghostnet.fishing.model.MeldendePerson;
import de.ghostnet.fishing.model.StatusTyp;
import de.ghostnet.fishing.repository.BergendePersonRepository;
import de.ghostnet.fishing.repository.GeisternetzRepository;
import de.ghostnet.fishing.repository.MeldendePersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Befüllt die In-Memory-Datenbank beim Start mit Beispieldaten.
 * <p>
 * Programmatische Initialisierung statt {@code data.sql}: Bei der
 * JOINED-Vererbung mit {@code GenerationType.IDENTITY} würden manuell in
 * {@code data.sql} vergebene IDs mit dem Identity-Zähler von Hibernate
 * kollidieren. Über die Repositories vergibt JPA die IDs konsistent und
 * verteilt die Datensätze korrekt auf Basis- und Unterklassentabellen.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final GeisternetzRepository geisternetzRepository;
    private final MeldendePersonRepository meldendePersonRepository;
    private final BergendePersonRepository bergendePersonRepository;

    public DataInitializer(GeisternetzRepository geisternetzRepository,
                           MeldendePersonRepository meldendePersonRepository,
                           BergendePersonRepository bergendePersonRepository) {
        this.geisternetzRepository = geisternetzRepository;
        this.meldendePersonRepository = meldendePersonRepository;
        this.bergendePersonRepository = bergendePersonRepository;
    }

    @Override
    public void run(String... args) {
        if (geisternetzRepository.count() > 0) {
            return; // bereits initialisiert
        }

        // Bergende Personen
        BergendePerson annaSchmidt = bergendePersonRepository.save(
                new BergendePerson("Anna Schmidt", "+49 151 1234567"));
        BergendePerson joaoSilva = bergendePersonRepository.save(
                new BergendePerson("Jo\u00e3o Silva", "+351 912 345 678"));

        // Meldende Personen (teils anonym)
        MeldendePerson anonym1 = meldendePersonRepository.save(
                new MeldendePerson(null, null, true));
        MeldendePerson anonym2 = meldendePersonRepository.save(
                new MeldendePerson(null, null, true));
        MeldendePerson larsBecker = meldendePersonRepository.save(
                new MeldendePerson("Lars Becker", "+49 170 9876543", false));
        MeldendePerson mariaKowalska = meldendePersonRepository.save(
                new MeldendePerson("Maria Kowalska", "+48 600 123 456", false));

        // 7 Geisternetze weltweit, mit unterschiedlichen Status
        speichere(54.50, 7.50, GroesseTyp.GROSS, StatusTyp.GEMELDET, null, anonym1);            // Nordsee
        speichere(55.00, 15.00, GroesseTyp.MITTEL, StatusTyp.GEMELDET, null, larsBecker);        // Ostsee
        speichere(40.00, 14.00, GroesseTyp.KLEIN, StatusTyp.BERGUNG_BEVORSTEHEND, joaoSilva, mariaKowalska); // Mittelmeer
        speichere(35.00, -145.00, GroesseTyp.SEHR_GROSS, StatusTyp.GEMELDET, null, anonym2);     // Pazifik
        speichere(38.50, -10.00, GroesseTyp.MITTEL, StatusTyp.BERGUNG_BEVORSTEHEND, annaSchmidt, larsBecker); // Atlantik
        speichere(-10.00, 70.00, GroesseTyp.GROSS, StatusTyp.GEMELDET, null, mariaKowalska);     // Indischer Ozean
        speichere(58.00, 5.00, GroesseTyp.KLEIN, StatusTyp.GEBORGEN, annaSchmidt, anonym1);      // Norwegen (bereits geborgen)
    }

    private void speichere(double lat, double lng, GroesseTyp groesse, StatusTyp status,
                           BergendePerson berger, MeldendePerson melder) {
        Geisternetz netz = new Geisternetz(lat, lng, groesse);
        netz.setStatus(status);
        netz.setBergendePerson(berger);
        netz.setMelder(melder);
        geisternetzRepository.save(netz);
    }
}
