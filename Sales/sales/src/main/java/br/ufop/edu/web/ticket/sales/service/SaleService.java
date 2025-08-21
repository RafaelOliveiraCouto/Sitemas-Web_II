package br.ufop.edu.web.ticket.sales.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.ufop.edu.web.ticket.sales.converters.SalesConverter;
import br.ufop.edu.web.ticket.sales.domains.SaleDomain;
import br.ufop.edu.web.ticket.sales.domains.usecases.sales.CreateSaleUseCase;
import br.ufop.edu.web.ticket.sales.dtos.externals.notifications.CreateNotificationDTO;
import br.ufop.edu.web.ticket.sales.dtos.externals.notifications.NotificationDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.CreateSaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.DeleteSaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.SaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.UpdateSaleDTO;
import br.ufop.edu.web.ticket.sales.enums.EnumSalesType;
import br.ufop.edu.web.ticket.sales.models.EventsModel;
import br.ufop.edu.web.ticket.sales.models.SalesModel;
import br.ufop.edu.web.ticket.sales.repositories.IEventsRepository;
import br.ufop.edu.web.ticket.sales.repositories.ISalesRepository;
import br.ufop.edu.web.ticket.sales.service.clients.NotificationServiceClient;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SaleService {
    private ISalesRepository salesRepository;
    private IEventsRepository eventsRepository;
    private NotificationServiceClient notificationServiceClient;

    // Create -----------------------------------------------------------------------------------------------     C
    public SaleDTO createSales(CreateSaleDTO createSaleDTO){
        Optional<EventsModel> optionalEventsModel = eventsRepository.findById(createSaleDTO.getEventId());

        if (optionalEventsModel.isEmpty()) {throw new RuntimeException("Event not found.");}

        SaleDomain saleDomain = SalesConverter.toSaleDomain(createSaleDTO);
        CreateSaleUseCase createSaleUseCase = new CreateSaleUseCase(saleDomain);
        createSaleUseCase.validate();

        SalesModel salesModel = SalesConverter.toSalesModel(saleDomain);
        salesModel.setEventsModel(optionalEventsModel.get());

        salesModel = salesRepository.save(salesModel);
        sendNotification(salesModel);

        return SalesConverter.toSaleDTO(salesModel);
    }

    // Read -------------------------------------------------------------------------------------------------     R
    public List<SaleDTO> getAllSales(){
        return salesRepository.findAll().stream().map(SalesConverter::toSaleDTO).toList();
    }

    public List<SaleDTO> getAllSalesByUser_id(String user_id){
        UUID uuid = UUID.fromString(user_id);
        List<SalesModel> salesModelList = salesRepository.findByUserId(uuid);
        return salesModelList.stream().map(SalesConverter::toSaleDTO).toList();
    }

    public List<SaleDTO> getAllSalesBySaleDate(String saleDate) {
        List<SalesModel> salesModelList = salesRepository.findAllBySaleDateAsString(saleDate);
        return salesModelList.stream().map(SalesConverter::toSaleDTO).toList();
    }

    public List<SaleDTO> getAllSalesBySalesStatus(String salesStatus){
        EnumSalesType enumStatus = EnumSalesType.valueOf(salesStatus.toUpperCase());
        List<SalesModel> salesModelList = salesRepository.findBySalesStatus(enumStatus);
        return salesModelList.stream().map(SalesConverter::toSaleDTO).toList();
    }

    // Update -----------------------------------------------------------------------------------------------     U
    public SaleDTO updateSales(UpdateSaleDTO updateSaleDTO){
        Optional<EventsModel> optionalEventsModel = eventsRepository.findById(updateSaleDTO.getEventId());

        if (optionalEventsModel.isEmpty()) {throw new RuntimeException("Event not found.");}

        Optional<SalesModel> optionalSalesModel = salesRepository.findById(updateSaleDTO.getId());

        if (optionalSalesModel.isEmpty()) {throw new RuntimeException("Sales not found.");}

        SaleDomain saleDomain = SalesConverter.toSaleDomain(updateSaleDTO);
        //Validações...
        SalesModel salesModel = SalesConverter.toSalesModel(saleDomain);
        return SalesConverter.toSaleDTO(salesRepository.save(salesModel));
    }

    // Delete -----------------------------------------------------------------------------------------------     D
    public void deleteSales(DeleteSaleDTO deleteSaleDTO){
        Optional<SalesModel> optionalSalesModel = salesRepository.findById(deleteSaleDTO.id());

        if (optionalSalesModel.isEmpty()) {throw new RuntimeException("Sales not found.");}

        salesRepository.delete(optionalSalesModel.get());
    }

    // ------------------------------------------------------------------------------------------------------
    private void sendNotification(SalesModel salesModel){
        CreateNotificationDTO createNotificationDTO = new CreateNotificationDTO(salesModel.getUserId(),
                                                          "Sales",
                                                          "MESSAGE",
                                                          "Ticket Sales",
                                                          "Event "+ salesModel.getEventsModel().getDescription());
        NotificationDTO notificationDTO = notificationServiceClient.create(createNotificationDTO);
        System.out.println(notificationDTO);
    }
}
