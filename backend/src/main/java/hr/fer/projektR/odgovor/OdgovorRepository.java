package hr.fer.projektR.odgovor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OdgovorRepository extends JpaRepository<Odgovor, Long> {
}
