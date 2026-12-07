package hr.fer.projektR.Anketa;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnketaRepository extends JpaRepository<Anketa, Long> {
}
