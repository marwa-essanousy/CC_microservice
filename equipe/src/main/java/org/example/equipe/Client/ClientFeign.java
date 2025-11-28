package org.example.equipe.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient
public class ClientFeign {
    @FeignClient(name = "joueurs",url = "http://localhost:8081")
    public interface JoueurRestFeign {
        @GetMapping("v1/joueurs/{id}")

    }
}
