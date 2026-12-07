package hr.fer.projektR.Anketa;

import hr.fer.projektR.Korisnik.Korisnik;
import hr.fer.projektR.Pitanje.Pitanje;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ankete")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Anketa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String naziv;

    private String opis;

    private LocalDateTime vrijemeKreiranja;

    private LocalDateTime vrijemeZatvaranja;

    @OneToMany(mappedBy = "anketa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pitanje> pitanja;

    @ManyToOne
    private Korisnik autor;
}
