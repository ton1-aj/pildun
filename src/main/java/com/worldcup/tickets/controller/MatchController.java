package com.worldcup.tickets.controller;

import com.worldcup.tickets.service.MatchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/matches")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public String listMatches(@RequestParam(required = false) String stage, Model model) {
        if (stage != null && !stage.isEmpty()) {
            model.addAttribute("matches", matchService.getMatchesByStage(stage));
            model.addAttribute("activeStage", stage);
        } else {
            model.addAttribute("matches", matchService.getAllMatches());
            model.addAttribute("activeStage", "all");
        }
        return "matches";
    }

    @GetMapping("/{id}")
    public String matchDetail(@PathVariable Long id, Model model) {
        return matchService.getMatchById(id)
                .map(match -> {
                    model.addAttribute("match", match);
                    return "match-detail";
                })
                .orElse("redirect:/matches");
    }
}
