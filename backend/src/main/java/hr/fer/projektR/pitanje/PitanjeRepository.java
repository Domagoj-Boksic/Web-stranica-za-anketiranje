package hr.fer.projektR.pitanje;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PitanjeRepository extends JpaRepository<Pitanje, Long> {
}
