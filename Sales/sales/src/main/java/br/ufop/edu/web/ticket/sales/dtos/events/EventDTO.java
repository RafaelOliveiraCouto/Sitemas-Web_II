package br.ufop.edu.web.ticket.sales.dtos.events;

import java.time.LocalDateTime;
import java.util.UUID;

import br.ufop.edu.web.ticket.sales.enums.EnumEventsType;

public record EventDTO(
    UUID id,
    String description,
    EnumEventsType eventsType,
    LocalDateTime date,
    float price
) {}
