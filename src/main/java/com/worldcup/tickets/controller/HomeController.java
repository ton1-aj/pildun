package com.worldcup.tickets.controller;

import com.worldcup.tickets.service.MatchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final MatchService matchService;

    public HomeController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping("/")
    public String home(Model model) {
        // Show a few featured matches on the homepage
        model.addAttribute("featuredMatches", matchService.getAllMatches().stream().limit(3).toList());
        model.addAttribute("totalMatches", matchService.getAllMatches().size());
        return "index";
    }
}
