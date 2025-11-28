package org.example.equipe.Entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "Equipe")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class Equipe {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_equipe;
    private Integer code;
    private String libelle;
    private Long id_joueur;
    private String reponsable;
}
