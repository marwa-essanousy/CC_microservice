package org.example.equipe.Repository;

import org.example.equipe.Entities.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EquipeRepository extends JpaRepository<Equipe, Integer> {


}
