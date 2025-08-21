package br.ufop.edu.web.ticket.sales.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.ufop.edu.web.ticket.sales.dtos.events.CreateEventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.DeleteEventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.EventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.UpdateEventDTO;
import br.ufop.edu.web.ticket.sales.service.EventService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/sales/events")
@AllArgsConstructor
public class EventController {
    private final EventService eventService;

    // Create ------------------------------------------------------- C
    @PostMapping
    public ResponseEntity<EventDTO> createEvents(@RequestBody CreateEventDTO createEventDTO){
        EventDTO eventDTO = eventService.createEvents(createEventDTO);

        if (eventDTO == null) {return ResponseEntity.badRequest().build();}

        return ResponseEntity.ok(eventDTO);
    }

    // Read --------------------------------------------------------- R
    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents(){
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<EventDTO> getEventBtId(@PathVariable String id){
        EventDTO eventDTO = eventService.getEventById(id);
        if (eventDTO == null) {return ResponseEntity.badRequest().build();}
        return ResponseEntity.ok(eventDTO);
    }

    @GetMapping("/{price}")
    public ResponseEntity<List<EventDTO>> getAllEventsByPrice(@PathVariable String price){
        List<EventDTO> listEventDTO = eventService.getAllEventsByPrice(price);
        return ResponseEntity.ok(listEventDTO);
    }

    // Update ------------------------------------------------------- U
    @PutMapping
    public ResponseEntity<EventDTO> updateEvents(@RequestBody UpdateEventDTO updateEventDTO){
        EventDTO eventDTO = eventService.updateEvents(updateEventDTO);

        if (eventDTO == null) {return ResponseEntity.badRequest().build();}

        return ResponseEntity.ok(eventDTO);
    }

    // Delete ------------------------------------------------------- D
    @DeleteMapping("/remove")
    public ResponseEntity<Object> deleteEvent(@RequestBody DeleteEventDTO deleteEventDTO){
        eventService.deleteEvents(deleteEventDTO);
        return ResponseEntity.ok("Event has been deleted.");
    }
}

// @PostMapping     -> Create   |   C
// @GetMapping      -> Read     |   R
// @PutMapping      -> Upadate  |   U
// @DeleteMapping   -> Delete   |   D
