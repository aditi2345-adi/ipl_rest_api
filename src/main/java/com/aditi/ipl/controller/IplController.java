package com.aditi.ipl.controller;

import com.aditi.ipl.model.Player;
import com.aditi.ipl.model.Team;
import com.aditi.ipl.service.IplService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class IplController {
    private final IplService iplService;

    public IplController(IplService iplService) {
        this.iplService = iplService;
    }

    @GetMapping("/teams")
    public List<Team> getAllTeams() {
        return iplService.getAllTeams();
    }

    @GetMapping("/teams/{id}")
    public ResponseEntity<Team> getTeamById(@PathVariable Long id) {
        return iplService.getTeamById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/teams/{id}/players")
    public List<Player> getPlayersByTeam(@PathVariable Long id) {
        return iplService.getPlayersByTeam(id);
    }

    @PostMapping("/players")
    public ResponseEntity<Player> addPlayer(@RequestBody Player player) {
        Player savedPlayer = iplService.addPlayer(player);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPlayer);
    }
}
