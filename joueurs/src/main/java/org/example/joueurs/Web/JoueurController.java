package org.example.joueurs.Web;

import org.example.joueurs.Dto.RequestJoueurDto;
import org.example.joueurs.Entities.Joueur;
import org.example.joueurs.Repository.JoueurRepository;
import org.example.joueurs.Service.JoueurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/joueurs")
public class JoueurController {

    private JoueurService joueurService;

    public JoueurController(JoueurService joueurService) {

        this.joueurService = joueurService;
    }
    @PostMapping
    public ResponseEntity<JoueurService> add(@RequestBody RequestJoueurDto requestJoueurDto){
        return ResponseEntity.ok(joueurService.addJoueur(requestJoueurDto));
    }
    @GetMapping
    public ResponseEntity<List<JoueurRepository>> GetAll(){
        return ResponseEntity.ok(joueurService.getJoueurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Joueur> GetById(@PathVariable Long id){
        return ResponseEntity.ok(joueurService.getJoueurById(Math.toIntExact(id)));
    }

}





















