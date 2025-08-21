package br.ufop.edu.web.ticket.sales.dtos.sales;

import java.time.LocalDateTime;
import java.util.UUID;

import br.ufop.edu.web.ticket.sales.dtos.events.EventDTO;
import br.ufop.edu.web.ticket.sales.enums.EnumSalesType;

public record SaleDTO(
    UUID id,
    UUID user_id,
    EventDTO eventDTO,
    LocalDateTime saleDate,
    EnumSalesType salesStatus,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
