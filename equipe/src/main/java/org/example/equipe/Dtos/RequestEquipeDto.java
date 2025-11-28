package org.example.equipe.Dtos;

public class RequestEquipeDto {
    private Long id_equipe;
    private Integer code;
    private String libelle;
    private Long id_joueur;
    private String reponsable;

    public Long getId_joueur() {
        return id_joueur;
    }

    public void setId_joueur(Long id_joueur) {
        this.id_joueur = id_joueur;
    }

    public String getReponsable() {
        return reponsable;
    }

    public void setReponsable(String reponsable) {
        this.reponsable = reponsable;
    }

    public RequestEquipeDto(Long id_equipe, Integer code, String libelle, Long id_joueur, String reponsable) {
        this.id_equipe = id_equipe;
        this.code = code;
        this.libelle = libelle;
        this.id_joueur = id_joueur;
        this.reponsable = reponsable;
    }

    public Long getId_equipe() {
        return id_equipe;
    }

    public void setId_equipe(Long id_equipe) {
        this.id_equipe = id_equipe;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
