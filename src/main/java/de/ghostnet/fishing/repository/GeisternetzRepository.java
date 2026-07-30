package de.ghostnet.fishing.repository;

import de.ghostnet.fishing.model.Geisternetz;
import de.ghostnet.fishing.model.StatusTyp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

/**
 * Spring-Data-JPA-Repository für {@link Geisternetz}.
 * CRUD-Methoden werden von {@link JpaRepository} bereitgestellt; die
 * Abfragen unten werden von Spring Data automatisch aus dem Methodennamen
 * abgeleitet (Query Derivation) – kein manueller EntityManager nötig.
 */
@Repository
public interface GeisternetzRepository extends JpaRepository<Geisternetz, Long> {

    List<Geisternetz> findByStatusOrderByIdAsc(StatusTyp status);

    List<Geisternetz> findByStatusInOrderByIdAsc(Collection<StatusTyp> statuses);
}
