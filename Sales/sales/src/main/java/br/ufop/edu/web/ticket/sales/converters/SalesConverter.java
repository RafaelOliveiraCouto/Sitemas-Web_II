package br.ufop.edu.web.ticket.sales.converters;

import br.ufop.edu.web.ticket.sales.domains.EventDomain;
import br.ufop.edu.web.ticket.sales.domains.SaleDomain;
import br.ufop.edu.web.ticket.sales.dtos.sales.CreateSaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.SaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.UpdateSaleDTO;
import br.ufop.edu.web.ticket.sales.models.SalesModel;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class SalesConverter {
// CRU + Domain->Model
    // Create -> C
    public static SaleDomain toSaleDomain(CreateSaleDTO createSaleDTO){
        EventDomain eventDomain = EventDomain.builder()
            .id(createSaleDTO.getEventId()).build();

        return SaleDomain.builder()
                            .user_id(createSaleDTO.getUserId())
                            .eventDomain(eventDomain)
                            .saleDate(createSaleDTO.getSaleDate())
                            .build();
    }

    // Read -> R
    public static SaleDTO toSaleDTO(SalesModel salesModel){
        return new SaleDTO(
            salesModel.getId(),
            salesModel.getUserId(),
            EventConverter.toEventDTO(salesModel.getEventsModel()),
            salesModel.getSaleDate(),
            salesModel.getSalesStatus(),
            salesModel.getCreatedAt(),
            salesModel.getUpdatedAt()
        );
    }

    // Update -> U
    public static SaleDomain toSaleDomain(UpdateSaleDTO updateSaleDTO){
        EventDomain eventDomain = EventDomain.builder()
            .id(updateSaleDTO.getEventId()).build();

        return SaleDomain.builder()
                            .id(updateSaleDTO.getId())
                            .user_id(updateSaleDTO.getUserId())
                            .eventDomain(eventDomain)
                            .saleDate(updateSaleDTO.getSaleDate())
                            .salesStatus(updateSaleDTO.getSalesStatus())
                            .build();
    }

    // Domain->Model
    public static SalesModel toSalesModel(SaleDomain saleDomain){
        return SalesModel.builder()
                            .id(saleDomain.getId())
                            .userId(saleDomain.getUser_id())
                            .eventsModel(EventConverter.toEventModel(saleDomain.getEventDomain()))
                            .saleDate(saleDomain.getSaleDate())
                            .salesStatus(saleDomain.getSalesStatus())
                            .build();
                            
    }

}
