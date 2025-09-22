package com.example.ems.controller;

import com.example.ems.model.TicketType;
import com.example.ems.repository.TicketTypeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class TicketTypeController {
    private final TicketTypeRepository ticketTypeRepo;

    public TicketTypeController(TicketTypeRepository ticketTypeRepo) {
        this.ticketTypeRepo = ticketTypeRepo;
    }

    // ✅ List ticket types for a given event
    @GetMapping("/{eventId}/ticket-types")
    public ResponseEntity<?> getTicketTypes(@PathVariable Long eventId) {
        try {
            List<TicketType> types = ticketTypeRepo.findByEventId(eventId);
            return ResponseEntity.ok(types);
        } catch (Exception ex) {
            return ResponseEntity.status(500).body("Server error: " + ex.getMessage());
        }
    }
}
