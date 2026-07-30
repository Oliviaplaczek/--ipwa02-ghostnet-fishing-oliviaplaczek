package de.ghostnet.fishing.repository;

import de.ghostnet.fishing.model.MeldendePerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeldendePersonRepository extends JpaRepository<MeldendePerson, Long> {
}
