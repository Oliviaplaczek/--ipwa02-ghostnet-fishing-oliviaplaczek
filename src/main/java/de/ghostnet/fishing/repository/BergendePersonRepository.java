package de.ghostnet.fishing.repository;

import de.ghostnet.fishing.model.BergendePerson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BergendePersonRepository extends JpaRepository<BergendePerson, Long> {
}
