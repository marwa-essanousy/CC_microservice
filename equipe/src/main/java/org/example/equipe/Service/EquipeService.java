package org.example.equipe.Service;

import org.example.equipe.Dtos.RequestEquipeDto;
import org.example.equipe.Dtos.ResponseEquipeDto;
import org.example.equipe.Entities.Equipe;
import org.example.equipe.Repository.EquipeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipeService {
    private EquipeRepository equipeRepository;

    public EquipeService(EquipeRepository equipeRepository) {
        this.equipeRepository = equipeRepository;

    }
    public List<Equipe> getEquipes() {
        return equipeRepository.findAll();
    }
    public Equipe getEquipeById(int id) {
        equipeRepository.findById(id);
        return equipeRepository.findById(id).get();
    }
    public EquipeService addEquipe(RequestEquipeDto equipe) {
        equipeRepository.save(equipe);
        return this;
    }
    public EquipeService updateEquipe(Equipe equipe, ResponseEquipeDto dto) {
        if (dto.getCode() != equipe.getCode()) dto.setCode(equipe.getCode());
        if (dto.getLibelle() != equipe.getLibelle()) dto.setLibelle(equipe.getLibelle());
        equipeRepository.save(equipe);
        return this;
    }

    public EquipeService removeEquipe(Equipe equipe) {
        equipeRepository.delete(equipe);
        return this;
    }


}

