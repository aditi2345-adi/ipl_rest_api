package com.aditi.ipl.model;

public class Player {
    private Long id;
    private String name;
    private Long teamId;
    private String role;

    public Player() {}

    public Player(Long id, String name, Long teamId, String role) {
        this.id = id;
        this.name = name;
        this.teamId = teamId;
        this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
