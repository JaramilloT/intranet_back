package com.intranet.demo.controller;

import com.intranet.demo.entity.Event;
import com.intranet.demo.service.EventService;
import com.intranet.demo.entity.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*", maxAge = 3600)
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public ResponseEntity<?> getAllEvents() {
        List<Event> events = eventService.findAll();
        return ResponseEntity.ok(new ApiResponse(true, "Eventos obtenidos", events));
    }

    @PostMapping
    public ResponseEntity<?> createEvent(@RequestBody Event event) {
        Event saved = eventService.save(event);
        return ResponseEntity.ok(new ApiResponse(true, "Evento creado", saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Long id) {
        eventService.delete(id);
        return ResponseEntity.ok(new ApiResponse(true, "Evento eliminado"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable Long id, @RequestBody Event eventDetails) {
        Optional<Event> optionalEvent = eventService.findById(id);
        if (optionalEvent.isEmpty()) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Evento no encontrado con id " + id, null));
        }

        Event event = optionalEvent.get();
        event.setTitle(eventDetails.getTitle());
        event.setDescription(eventDetails.getDescription());
        event.setDate(eventDetails.getDate());

        Event updatedEvent = eventService.save(event);

        return ResponseEntity.ok(new ApiResponse(true, "Evento actualizado", updatedEvent));
    }
}