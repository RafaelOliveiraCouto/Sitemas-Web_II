package br.ufop.edu.web.ticket.sales.dtos.events;

import java.time.LocalDateTime;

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
public class CreateEventDTO {
    private String description;
    private EnumEventsType eventsType;
    private LocalDateTime date;
    private LocalDateTime startSales;
    private LocalDateTime endSales;
    private float price;
}
