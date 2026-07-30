package de.ghostnet.fishing.service;

import de.ghostnet.fishing.model.BergendePerson;
import de.ghostnet.fishing.model.Geisternetz;
import de.ghostnet.fishing.model.GroesseTyp;
import de.ghostnet.fishing.model.MeldendePerson;
import de.ghostnet.fishing.model.StatusTyp;
import de.ghostnet.fishing.repository.GeisternetzRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/**
 * Zentrale Geschäftslogik rund um Geisternetze.
 * <p>
 * Hier liegen insbesondere die erlaubten Status-Übergänge. Sie werden bewusst
 * nur in eine Richtung zugelassen:
 * <pre>GEMELDET → BERGUNG_BEVORSTEHEND → GEBORGEN</pre>
 */
@Service

public class GeisternetzService {

    /** Noch zu bergende ("offene") Netze: gemeldet oder Bergung bevorstehend. */
    private static final Set<StatusTyp> OFFENE_STATI =
            EnumSet.of(StatusTyp.GEMELDET, StatusTyp.BERGUNG_BEVORSTEHEND);

    private final GeisternetzRepository geisternetzRepository;

    public GeisternetzService(GeisternetzRepository geisternetzRepository) {
        this.geisternetzRepository = geisternetzRepository;
    }

    /** User Story 1: Geisternetz (ggf. anonym) erfassen. */
    @Transactional
    public Geisternetz meldeGeisternetz(double latitude, double longitude,
                                        GroesseTyp groesse, MeldendePerson melder) {
        Geisternetz netz = new Geisternetz(latitude, longitude, groesse);
        netz.setStatus(StatusTyp.GEMELDET);
        netz.setMelder(melder);
        return geisternetzRepository.save(netz);
    }

    /** User Story 3: alle noch zu bergenden Netze. */
    @Transactional(readOnly = true)
    public List<Geisternetz> findeOffeneNetze() {
        return geisternetzRepository.findByStatusInOrderByIdAsc(OFFENE_STATI);
    }

    /** User Story 5 (COULD): Netze für die Weltkarte – ebenfalls die offenen Netze. */
    @Transactional(readOnly = true)
    public List<Geisternetz> findeNetzeFuerKarte() {
        return findeOffeneNetze();
    }

    @Transactional(readOnly = true)
    public Geisternetz findeById(Long id) {
        return geisternetzRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Geisternetz nicht gefunden: " + id));
    }

    /**
     * User Story 2: Eine bergende Person trägt sich für die Bergung ein.
     * Erlaubt nur, wenn das Netz noch im Status GEMELDET ist – damit ist
     * automatisch sichergestellt, dass maximal eine bergende Person zugeordnet wird.
     */
    @Transactional
    public void trageBergungEin(Long netzId, BergendePerson bergendePerson) {
        Geisternetz netz = findeById(netzId);
        if (netz.getStatus() != StatusTyp.GEMELDET) {
            throw new IllegalStateException(
                    "Für dieses Netz kann keine Bergung mehr eingetragen werden (aktueller Status: "
                            + netz.getStatus().getLabel() + ").");
        }
        netz.setBergendePerson(bergendePerson);
        netz.setStatus(StatusTyp.BERGUNG_BEVORSTEHEND);
        geisternetzRepository.save(netz);
    }

    /**
     * User Story 4: Eine bergende Person meldet ein Netz als geborgen.
     * Erlaubt nur den Übergang BERGUNG_BEVORSTEHEND → GEBORGEN.
     */
    @Transactional
    public void markiereAlsGeborgen(Long netzId) {
        Geisternetz netz = findeById(netzId);
        if (netz.getStatus() != StatusTyp.BERGUNG_BEVORSTEHEND) {
            throw new IllegalStateException(
                    "Nur Netze mit bevorstehender Bergung können als geborgen markiert werden (aktueller Status: "
                            + netz.getStatus().getLabel() + ").");
        }
        netz.setStatus(StatusTyp.GEBORGEN);
        geisternetzRepository.save(netz);
    }
}
