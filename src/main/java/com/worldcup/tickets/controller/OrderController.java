package com.worldcup.tickets.controller;

import com.worldcup.tickets.model.Match;
import com.worldcup.tickets.model.Order;
import com.worldcup.tickets.service.MatchService;
import com.worldcup.tickets.service.OrderService;
import com.worldcup.tickets.service.PdfService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;
    private final MatchService matchService;
    private final PdfService pdfService;

    public OrderController(OrderService orderService, MatchService matchService, PdfService pdfService) {
        this.orderService = orderService;
        this.matchService = matchService;
        this.pdfService = pdfService;
    }

    /**
     * Show checkout form pre-filled with match and category selection.
     */
    @GetMapping("/checkout")
    public String checkoutForm(@RequestParam Long matchId,
                               @RequestParam Long categoryId,
                               Model model) {
        return matchService.getMatchById(matchId)
                .map(match -> {
                    Order order = orderService.prepareOrder(matchId, categoryId);
                    model.addAttribute("order", order);
                    model.addAttribute("match", match);

                    match.getTicketCategories().stream()
                            .filter(c -> c.getId().equals(categoryId))
                            .findFirst()
                            .ifPresent(cat -> model.addAttribute("category", cat));

                    return "checkout";
                })
                .orElse("redirect:/matches");
    }

    /**
     * Process the order form submission.
     */
    @PostMapping("/process")
    public String processOrder(@Valid @ModelAttribute("order") Order order,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            // Re-populate match and category for the form
            if (order.getMatchId() != null) {
                matchService.getMatchById(order.getMatchId()).ifPresent(match -> {
                    model.addAttribute("match", match);
                    match.getTicketCategories().stream()
                            .filter(c -> c.getId().equals(order.getCategoryId()))
                            .findFirst()
                            .ifPresent(cat -> model.addAttribute("category", cat));
                });
            }
            return "checkout";
        }

        Order confirmed = orderService.processOrder(order);
        return "redirect:/order/confirmation/" + confirmed.getOrderId();
    }

    /**
     * Show order confirmation page.
     */
    @GetMapping("/confirmation/{orderId}")
    public String confirmation(@PathVariable String orderId, Model model) {
        return orderService.getOrderById(orderId)
                .map(order -> {
                    model.addAttribute("order", order);
                    matchService.getMatchById(order.getMatchId())
                            .ifPresent(match -> model.addAttribute("match", match));
                    return "confirmation";
                })
                .orElse("redirect:/");
    }

    /**
     * Download tiket sebagai PDF.
     */
    @GetMapping("/confirmation/{orderId}/pdf")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable String orderId) {
        Order order = orderService.getOrderById(orderId).orElse(null);
        if (order == null) {
            return ResponseEntity.notFound().build();
        }
        Match match = matchService.getMatchById(order.getMatchId()).orElse(null);
        if (match == null) {
            return ResponseEntity.notFound().build();
        }
        try {
            byte[] pdfBytes = pdfService.generateTicketPdf(order, match);
            String filename = "tiket-worldcup-" + orderId + ".pdf";
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + filename + "\"")
                    .body(pdfBytes);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
