package org.example.equipe.Web;

import org.example.equipe.Dtos.RequestEquipeDto;
import org.example.equipe.Entities.Equipe;
import org.example.equipe.Service.EquipeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/equipes")
public class EquipeController {

    private EquipeService equipeService;

    public EquipeController(EquipeService equipeService) {

        this.equipeService = equipeService;
    }
    @PostMapping
    public ResponseEntity<EquipeService> add(@RequestBody RequestEquipeDto requestEquipeDto){
        return ResponseEntity.ok(equipeService.addEquipe(requestEquipeDto));
    }
    @GetMapping
    public ResponseEntity<List<Equipe>> GetAll(){
        return ResponseEntity.ok(equipeService.getEquipes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipe> GetById(@PathVariable Long id){
        return ResponseEntity.ok(equipeService.getEquipeById(Math.toIntExact(id)));
    }

}
