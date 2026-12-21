package com.aditi.ipl.service;

import com.aditi.ipl.model.Player;
import com.aditi.ipl.model.Team;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class IplService {
    private final List<Team> teams = new ArrayList<>();
    private final List<Player> players = new ArrayList<>();
    private final AtomicLong playerIdSequence = new AtomicLong(100);

    public IplService() {
        teams.add(new Team(1L, "Mumbai Indians", "Mumbai"));
        teams.add(new Team(2L, "Chennai Super Kings", "Chennai"));
        teams.add(new Team(3L, "Royal Challengers Bengaluru", "Bengaluru"));
        teams.add(new Team(4L, "Kolkata Knight Riders", "Kolkata"));

        players.add(new Player(1L, "Rohit Sharma", 1L, "Batter"));
        players.add(new Player(2L, "Jasprit Bumrah", 1L, "Bowler"));
        players.add(new Player(3L, "MS Dhoni", 2L, "Wicket-keeper Batter"));
        players.add(new Player(4L, "Virat Kohli", 3L, "Batter"));
    }

    public List<Team> getAllTeams() {
        return teams;
    }

    public Optional<Team> getTeamById(Long id) {
        return teams.stream().filter(team -> team.getId().equals(id)).findFirst();
    }

    public List<Player> getPlayersByTeam(Long teamId) {
        return players.stream()
                .filter(player -> player.getTeamId().equals(teamId))
                .collect(Collectors.toList());
    }

    public Player addPlayer(Player player) {
        player.setId(playerIdSequence.incrementAndGet());
        players.add(player);
        return player;
    }
}
