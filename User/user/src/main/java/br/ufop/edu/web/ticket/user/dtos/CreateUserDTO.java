package br.ufop.edu.web.ticket.user.dtos;

import br.ufop.edu.web.ticket.user.enums.EnumUserType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserDTO {
    private String name;
    private String creditCardNumber;

    private String email;
    private String password;

    private String city;

    private EnumUserType userType;
}
