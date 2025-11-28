package org.example.joueurs.Service;

import org.example.joueurs.Dto.RequestJoueurDto;
import org.example.joueurs.Dto.ResponseJoueurDto;
import org.example.joueurs.Entities.Joueur;
import org.example.joueurs.Repository.JoueurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JoueurService {
    private JoueurRepository joueurRepository;

    public JoueurService(JoueurRepository joueurRepository) {
        this.joueurRepository = joueurRepository;
    }

    public  List<JoueurRepository> getJoueurs() {
        return joueurRepository.findAll();
    }
    public Joueur getJoueurById(int id) {
        joueurRepository.findById(id);
        return (Joueur) joueurRepository.findById(id).get();
    }
    public JoueurService addJoueur(RequestJoueurDto joueur) {
        joueurRepository.save(joueur);
        return this;
    }
    public JoueurService updateJoueur(Joueur joueur, ResponseJoueurDto dto) {
        if (dto.getNom() != joueur.getNom()) dto.setNom(joueur.getNom());
        if (dto.getPosition() != joueur.getPosition()) dto.setPosition(joueur.getPosition());
        if (dto.getSalaire() != joueur.getSalaire()) dto.setSalaire(joueur.getSalaire());
        if (dto.getNbr_buts() != joueur.getNbr_buts()) dto.setNbr_buts(joueur.getNbr_buts());
        joueurRepository.save(joueur);
        return this;
    }

    public JoueurService removeJoueur(Joueur joueur) {
        joueurRepository.delete(joueur);
        return this;
    }


}
