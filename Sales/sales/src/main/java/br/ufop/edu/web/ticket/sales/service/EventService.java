package br.ufop.edu.web.ticket.sales.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.ufop.edu.web.ticket.sales.converters.EventConverter;
import br.ufop.edu.web.ticket.sales.domains.EventDomain;
import br.ufop.edu.web.ticket.sales.domains.usecases.events.CreateEventUseCase;
import br.ufop.edu.web.ticket.sales.dtos.events.CreateEventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.DeleteEventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.EventDTO;
import br.ufop.edu.web.ticket.sales.dtos.events.UpdateEventDTO;
import br.ufop.edu.web.ticket.sales.models.EventsModel;
import br.ufop.edu.web.ticket.sales.repositories.IEventsRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EventService {
    private final IEventsRepository eventsRepository;

    // Create -----------------------------------------------------------------------------------------------     C
    public EventDTO createEvents(CreateEventDTO createEventDTO){
        EventDomain eventDomain = EventConverter.toEventDomain(createEventDTO);
        CreateEventUseCase createEventUseCase = new CreateEventUseCase(eventDomain);
        createEventUseCase.validate();

        EventsModel eventsModel = EventConverter.toEventModel(eventDomain);
        return EventConverter.toEventDTO(eventsRepository.save(eventsModel));
    }

    // Read -------------------------------------------------------------------------------------------------     R
    public List<EventDTO> getAllEvents(){
        return eventsRepository.findAll().stream().map(EventConverter::toEventDTO).toList();
    }

    public EventDTO getEventById(String id){
        UUID uuid = UUID.fromString(id);
        Optional<EventsModel> optionalEventsModel = eventsRepository.findById(uuid);

        if (optionalEventsModel.isEmpty()) {throw new RuntimeException("Event not found.");}

        EventsModel eventsModel = optionalEventsModel.get();
        return EventConverter.toEventDTO(eventsModel);
    }

    public List<EventDTO> getAllEventsByPrice(String price){
        Float preco = Float.valueOf(price);
        List<EventsModel> eventsModelList = eventsRepository.findByPrice(preco);
        return eventsModelList.stream().map(EventConverter::toEventDTO).toList();
    }

    // Update -----------------------------------------------------------------------------------------------     U
    public EventDTO updateEvents(UpdateEventDTO updateEventDTO){
        EventDomain eventDomain = EventConverter.toEventDomain(updateEventDTO);
        //Validações...
        Optional<EventsModel> optionalEventsModel = eventsRepository.findById(updateEventDTO.getId());

        if (optionalEventsModel.isEmpty()) {throw new RuntimeException("Event not found.");}

        EventsModel eventsModel = EventConverter.toEventModel(eventDomain);
        return EventConverter.toEventDTO(eventsRepository.save(eventsModel));
    }

    // Delete -----------------------------------------------------------------------------------------------     D
    public void deleteEvents(DeleteEventDTO deleteEventDTO){
        Optional<EventsModel> optionalEventsModel = eventsRepository.findById(deleteEventDTO.id());

        if (optionalEventsModel.isEmpty()) {throw new RuntimeException("Event not found.");}

        eventsRepository.delete(optionalEventsModel.get());
    }
}
