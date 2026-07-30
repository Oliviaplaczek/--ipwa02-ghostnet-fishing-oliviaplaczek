package de.ghostnet.fishing.service;

import de.ghostnet.fishing.model.BergendePerson;
import de.ghostnet.fishing.model.MeldendePerson;
import de.ghostnet.fishing.repository.BergendePersonRepository;
import de.ghostnet.fishing.repository.MeldendePersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service-Bean für die Erstellung von Personen.
 * Kapselt den Zugriff auf die Personen-Repositories und hält den Controller
 * frei von Persistenzdetails (Schichtentrennung).
 */
@Service
public class PersonService {

    private final MeldendePersonRepository meldendePersonRepository;
    private final BergendePersonRepository bergendePersonRepository;

    // Konstruktor-Injektion (von Spring bevorzugt – testbar, finale Felder)
    public PersonService(MeldendePersonRepository meldendePersonRepository,
                         BergendePersonRepository bergendePersonRepository) {
        this.meldendePersonRepository = meldendePersonRepository;
        this.bergendePersonRepository = bergendePersonRepository;
    }

    @Transactional
    public MeldendePerson erstelleMeldendePerson(String name, String telefonnummer, boolean anonym) {
        return meldendePersonRepository.save(new MeldendePerson(name, telefonnummer, anonym));
    }

    @Transactional
    public BergendePerson erstelleBergendePerson(String name, String telefonnummer) {
        return bergendePersonRepository.save(new BergendePerson(name, telefonnummer));
    }
}
