package br.ufop.edu.web.ticket.sales.domains;

import java.time.LocalDateTime;
import java.util.UUID;

import br.ufop.edu.web.ticket.sales.enums.EnumEventsType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventDomain {
    private UUID id;
    private String description;
    private EnumEventsType eventsType;
    private LocalDateTime date;
    private LocalDateTime startSales;
    private LocalDateTime endSales;
    private float price;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
