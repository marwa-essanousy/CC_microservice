package org.example.joueurs.Dto;

public class ResponseJoueurDto {
    private Long id;
    private String nom;
    private String position;
    private Integer salaire;
    private Integer nbr_buts;

    public ResponseJoueurDto(Long id, String nom, String position, Integer salaire, Integer nbr_buts) {
        this.id = id;
        this.nom = nom;
        this.position = position;
        this.salaire = salaire;
        this.nbr_buts = nbr_buts;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public Integer getSalaire() {
        return salaire;
    }

    public void setSalaire(Integer salaire) {
        this.salaire = salaire;
    }

    public Integer getNbr_buts() {
        return nbr_buts;
    }

    public void setNbr_buts(Integer nbr_buts) {
        this.nbr_buts = nbr_buts;
    }
}
