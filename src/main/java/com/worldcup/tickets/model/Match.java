package com.worldcup.tickets.model;

import java.time.LocalDateTime;
import java.util.List;

public class Match {

    private Long id;
    private String homeTeam;
    private String awayTeam;
    private String homeTeamFlag;
    private String awayTeamFlag;
    private LocalDateTime matchDate;
    private String stadium;
    private String city;
    private String country;
    private String stage; // Group Stage, Round of 16, Quarter Final, Semi Final, Final
    private String group;
    private List<TicketCategory> ticketCategories;

    public Match() {}

    public Match(Long id, String homeTeam, String awayTeam, String homeTeamFlag, String awayTeamFlag,
                 LocalDateTime matchDate, String stadium, String city, String country,
                 String stage, String group, List<TicketCategory> ticketCategories) {
        this.id = id;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeTeamFlag = homeTeamFlag;
        this.awayTeamFlag = awayTeamFlag;
        this.matchDate = matchDate;
        this.stadium = stadium;
        this.city = city;
        this.country = country;
        this.stage = stage;
        this.group = group;
        this.ticketCategories = ticketCategories;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHomeTeam() { return homeTeam; }
    public void setHomeTeam(String homeTeam) { this.homeTeam = homeTeam; }

    public String getAwayTeam() { return awayTeam; }
    public void setAwayTeam(String awayTeam) { this.awayTeam = awayTeam; }

    public String getHomeTeamFlag() { return homeTeamFlag; }
    public void setHomeTeamFlag(String homeTeamFlag) { this.homeTeamFlag = homeTeamFlag; }

    public String getAwayTeamFlag() { return awayTeamFlag; }
    public void setAwayTeamFlag(String awayTeamFlag) { this.awayTeamFlag = awayTeamFlag; }

    public LocalDateTime getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDateTime matchDate) { this.matchDate = matchDate; }

    public String getStadium() { return stadium; }
    public void setStadium(String stadium) { this.stadium = stadium; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }

    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    public List<TicketCategory> getTicketCategories() { return ticketCategories; }
    public void setTicketCategories(List<TicketCategory> ticketCategories) { this.ticketCategories = ticketCategories; }

    public String getMatchTitle() {
        return homeTeam + " vs " + awayTeam;
    }
}
