package hr.fer.projektR.anketa;

import hr.fer.projektR.korisnik.Korisnik;
import hr.fer.projektR.pitanje.Pitanje;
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

    public Anketa(String naziv, String opis, LocalDateTime vrijemeKreiranja,
                  LocalDateTime vrijemeZatvaranja, List<Pitanje> pitanja, Korisnik autor) {
        this.naziv = naziv;
        this.opis = opis;
        this.vrijemeKreiranja = vrijemeKreiranja;
        this.vrijemeZatvaranja = vrijemeZatvaranja;
        this.pitanja = pitanja;
        this.autor = autor;
    }
}
