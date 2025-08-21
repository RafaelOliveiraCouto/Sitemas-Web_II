package br.ufop.edu.web.ticket.sales.converters;

import br.ufop.edu.web.ticket.sales.domains.EventDomain;
import br.ufop.edu.web.ticket.sales.dtos.events.CreateEventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.EventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.UpdateEventDTO;
import br.ufop.edu.web.ticket.sales.models.EventsModel;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EventConverter {
// CRU + Domain->Model
    // Create -> C
    public static EventDomain toEventDomain(CreateEventDTO createEventDTO){
        return EventDomain.builder()
                            .description(createEventDTO.getDescription())
                            .eventsType(createEventDTO.getEventsType())
                            .date(createEventDTO.getDate())
                            .startSales(createEventDTO.getStartSales())
                            .endSales(createEventDTO.getEndSales())
                            .price(createEventDTO.getPrice())
                            .build();
    }

    // Read
    public static EventDTO toEventDTO(EventsModel eventsModel){
        return new EventDTO(
            eventsModel.getId(),
            eventsModel.getDescription(),
            eventsModel.getEventsType(),
            eventsModel.getDate(),
            eventsModel.getPrice()
        );
    }

    // Update
    public static EventDomain toEventDomain(UpdateEventDTO updateEventDTO){
        return EventDomain.builder()
                            .id(updateEventDTO.getId())
                            .description(updateEventDTO.getDescription())
                            .eventsType(updateEventDTO.getEventsType())
                            .date(updateEventDTO.getDate())
                            .startSales(updateEventDTO.getStartSales())
                            .endSales(updateEventDTO.getEndSales())
                            .price(updateEventDTO.getPrice())
                            .build();
    }

    // Domain->Model
    public static EventsModel toEventModel(EventDomain eventDomain){
        return EventsModel.builder()
                            .id(eventDomain.getId())
                            .description(eventDomain.getDescription())
                            .eventsType(eventDomain.getEventsType())
                            .date(eventDomain.getDate())
                            .startSales(eventDomain.getStartSales())
                            .endSales(eventDomain.getEndSales())
                            .price(eventDomain.getPrice())
                            .build();
    }

}
