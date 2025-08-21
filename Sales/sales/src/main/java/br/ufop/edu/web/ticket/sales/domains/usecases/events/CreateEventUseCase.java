package br.ufop.edu.web.ticket.sales.domains.usecases.events;

import br.ufop.edu.web.ticket.sales.domains.EventDomain;
import br.ufop.edu.web.ticket.sales.enums.EnumEventsType;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
public class CreateEventUseCase {
    EventDomain eventDomain;

    public void validate() {
        validateType();
    }

    private void validateType(){
        if (eventDomain.getEventsType() == null) {
            eventDomain.setEventsType(EnumEventsType.OUTROS);
        }
    }
}
