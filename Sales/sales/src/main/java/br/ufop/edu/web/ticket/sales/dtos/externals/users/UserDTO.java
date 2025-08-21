package br.ufop.edu.web.ticket.sales.dtos.externals.users;

import java.util.UUID;

public record UserDTO(UUID id, String name, String email) {
    
}
