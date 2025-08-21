package br.ufop.edu.web.notifications.dtos;

import java.util.UUID;

import br.ufop.edu.web.notifications.enums.EnumNotificationType;

public record CreateNotificationDTO(UUID userId, String service, 
                                    EnumNotificationType notificationType, 
                                    String subject, String content) {}
