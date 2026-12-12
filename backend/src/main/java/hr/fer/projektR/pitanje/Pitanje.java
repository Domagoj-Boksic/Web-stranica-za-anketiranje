package hr.fer.projektR.pitanje;

import hr.fer.projektR.anketa.Anketa;
import hr.fer.projektR.odgovor.Odgovor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "pitanja")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pitanje {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tekst;

    private Integer redniBroj;

    private Boolean obvezno;

    @Enumerated(EnumType.STRING)
    private VrstaPitanja vrstaPitanja;

    @OneToMany(mappedBy = "pitanje", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Odgovor> ponudeniOdgovori;

    @ManyToOne
    private Anketa anketa;

    public Pitanje(String tekst, Integer redniBroj, Boolean obvezno, VrstaPitanja vrstaPitanja,
                   List<Odgovor> ponudeniOdgovori) {
        this.tekst = tekst;
        this.redniBroj = redniBroj;
        this.obvezno = obvezno;
        this.vrstaPitanja = vrstaPitanja;
        this.ponudeniOdgovori = ponudeniOdgovori;
    }
}
