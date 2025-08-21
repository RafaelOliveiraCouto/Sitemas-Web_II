package br.ufop.edu.web.notifications.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.ufop.edu.web.notifications.dtos.CreateNotificationDTO;
import br.ufop.edu.web.notifications.dtos.NotificationDTO;
import br.ufop.edu.web.notifications.service.NotificationService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/notifications")
@AllArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping("/status")
    public ResponseEntity<String> status(){
        return ResponseEntity.ok("Notifications service is running");
    }

    @PostMapping
    public ResponseEntity<NotificationDTO> create(@RequestBody CreateNotificationDTO createNotificationDTO){
        NotificationDTO notificationDTO = notificationService.create(createNotificationDTO);
        return ResponseEntity.ok(notificationDTO);
    }
}
