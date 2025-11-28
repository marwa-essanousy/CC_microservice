package org.example.joueurs.Entities;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@NoArgsConstructor @AllArgsConstructor
@Table(name = "Joueur")
@Getter @Setter
public class Joueur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String position;
    private Integer salaire;
    private Integer nbr_buts;
}
