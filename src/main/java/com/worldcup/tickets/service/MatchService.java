package com.worldcup.tickets.service;

import com.worldcup.tickets.model.Match;
import com.worldcup.tickets.model.TicketCategory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class MatchService {

    private final List<Match> matches;

    public MatchService() {
        this.matches = initializeMatches();
    }

    public List<Match> getAllMatches() {
        return matches;
    }

    public List<Match> getMatchesByStage(String stage) {
        return matches.stream()
                .filter(m -> m.getStage().equalsIgnoreCase(stage))
                .toList();
    }

    public Optional<Match> getMatchById(Long id) {
        return matches.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public Optional<TicketCategory> getCategoryById(Long matchId, Long categoryId) {
        return getMatchById(matchId)
                .flatMap(match -> match.getTicketCategories().stream()
                        .filter(c -> c.getId().equals(categoryId))
                        .findFirst());
    }

    private List<Match> initializeMatches() {
        return Arrays.asList(
            // Group Stage
            createMatch(1L, "Brazil", "Argentina", "br", "ar",
                LocalDateTime.of(2026, 6, 15, 18, 0),
                "MetLife Stadium", "New York", "USA", "Group Stage", "Group A",
                750, 450, 250, 1500),

            createMatch(2L, "Germany", "France", "de", "fr",
                LocalDateTime.of(2026, 6, 16, 15, 0),
                "SoFi Stadium", "Los Angeles", "USA", "Group Stage", "Group B",
                700, 400, 200, 1400),

            createMatch(3L, "Spain", "Portugal", "es", "pt",
                LocalDateTime.of(2026, 6, 17, 21, 0),
                "Estadio Azteca", "Mexico City", "Mexico", "Group Stage", "Group C",
                680, 380, 180, 1300),

            createMatch(4L, "England", "Netherlands", "gb-eng", "nl",
                LocalDateTime.of(2026, 6, 18, 18, 0),
                "BC Place", "Vancouver", "Canada", "Group Stage", "Group D",
                620, 350, 160, 1200),

            createMatch(5L, "Japan", "South Korea", "jp", "kr",
                LocalDateTime.of(2026, 6, 19, 15, 0),
                "AT&T Stadium", "Dallas", "USA", "Group Stage", "Group E",
                600, 330, 150, 1150),

            createMatch(6L, "Morocco", "Senegal", "ma", "sn",
                LocalDateTime.of(2026, 6, 20, 21, 0),
                "Estadio BBVA", "Monterrey", "Mexico", "Group Stage", "Group F",
                550, 300, 130, 1100),

            // Round of 16
            createMatch(7L, "Brazil", "Germany", "br", "de",
                LocalDateTime.of(2026, 7, 4, 18, 0),
                "MetLife Stadium", "New York", "USA", "Round of 16", null,
                1200, 800, 450, 2500),

            createMatch(8L, "Spain", "England", "es", "gb-eng",
                LocalDateTime.of(2026, 7, 5, 21, 0),
                "SoFi Stadium", "Los Angeles", "USA", "Round of 16", null,
                1150, 750, 420, 2400),

            // Quarter Final
            createMatch(9L, "Brazil", "Spain", "br", "es",
                LocalDateTime.of(2026, 7, 10, 20, 0),
                "AT&T Stadium", "Dallas", "USA", "Quarter Final", null,
                2000, 1400, 800, 4500),

            // Semi Final
            createMatch(10L, "TBD", "TBD", "un", "un",
                LocalDateTime.of(2026, 7, 14, 20, 0),
                "MetLife Stadium", "New York", "USA", "Semi Final", null,
                3000, 2000, 1200, 6000),

            // Final
            createMatch(11L, "TBD", "TBD", "un", "un",
                LocalDateTime.of(2026, 7, 19, 20, 0),
                "MetLife Stadium", "New York", "USA", "Final", null,
                5000, 3500, 2000, 10000)
        );
    }

    private Match createMatch(Long id, String home, String away, String homeFlag, String awayFlag,
                               LocalDateTime date, String stadium, String city, String country,
                               String stage, String group,
                               double cat1Price, double cat2Price, double cat3Price, double vipPrice) {
        List<TicketCategory> categories = Arrays.asList(
            new TicketCategory(id * 10 + 1, "Category 1", "Kursi premium dekat lapangan", cat1Price, 500, "Zone A"),
            new TicketCategory(id * 10 + 2, "Category 2", "Kursi tengah dengan view terbaik", cat2Price, 800, "Zone B"),
            new TicketCategory(id * 10 + 3, "Category 3", "Kursi tribun atas", cat3Price, 1200, "Zone C"),
            new TicketCategory(id * 10 + 4, "VIP Hospitality", "Akses VIP lounge + makan malam eksklusif", vipPrice, 100, "VIP Zone")
        );
        return new Match(id, home, away, homeFlag, awayFlag, date, stadium, city, country, stage, group, categories);
    }
}
