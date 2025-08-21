package br.ufop.edu.web.ticket.sales.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.ufop.edu.web.ticket.sales.models.EventsModel;

public interface IEventsRepository extends JpaRepository<EventsModel, UUID>{

    List<EventsModel> findByPrice(float price);
}
