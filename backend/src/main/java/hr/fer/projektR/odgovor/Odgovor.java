package hr.fer.projektR.odgovor;

import hr.fer.projektR.pitanje.Pitanje;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "odgovori")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Odgovor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer redniBroj;

    private String tekst;

    @ManyToOne
    private Pitanje pitanje;

    public Odgovor(Integer redniBroj, String tekst) {
        this.redniBroj = redniBroj;
        this.tekst = tekst;
    }
}
