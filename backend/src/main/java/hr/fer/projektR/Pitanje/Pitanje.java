package hr.fer.projektR.Pitanje;

import hr.fer.projektR.Anketa.Anketa;
import hr.fer.projektR.Odgovor.Odgovor;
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
}
