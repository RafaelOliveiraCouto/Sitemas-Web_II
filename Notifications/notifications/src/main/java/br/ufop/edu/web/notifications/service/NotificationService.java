package br.ufop.edu.web.notifications.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.ufop.edu.web.notifications.converter.NotificationConverter;
import br.ufop.edu.web.notifications.domain.NotificationDomain;
import br.ufop.edu.web.notifications.dtos.CreateNotificationDTO;
import br.ufop.edu.web.notifications.dtos.NotificationDTO;
import br.ufop.edu.web.notifications.models.NotificationModel;
import br.ufop.edu.web.notifications.repositories.INotificationRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class NotificationService {

    private final INotificationRepository notificationRepository;

    public List<NotificationDTO> getAll(){
        return notificationRepository.findAll().stream().map(NotificationConverter::toNotificationDTO).toList();
    }

    public NotificationDTO create(CreateNotificationDTO createNotificationDTO){
        NotificationDomain notificationDomain = NotificationConverter.toNotificationDomain(createNotificationDTO);
        //Use case...
        //Converter a Entidade em JPA
        NotificationModel notificationModel = NotificationConverter.tNotificationModel(notificationDomain);
        //Persistencia
        return NotificationConverter.toNotificationDTO(notificationRepository.save(notificationModel));
    }

}
