package br.ufop.edu.web.ticket.user.domain.usecase;

import java.util.List;

import br.ufop.edu.web.ticket.user.domain.UserDomain;
import br.ufop.edu.web.ticket.user.models.UserModel;
import br.ufop.edu.web.ticket.user.repositories.IUserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
public class CreateUserUseCase {
    UserDomain userDomain;
    IUserRepository userRepository;

    public void validate(){
        // Regras de Negocio - Conforme com o caso de Uso
        validateName();
        validateEmail();

        // Demais validações ...
    }

    private void validateName(){
        if(this.userDomain.getName() == null) {throw new RuntimeException("Name is Null.");}
    }

    private void validateEmail() {
        if (this.userDomain.getEmail() == null || this.userDomain.getEmail().isBlank()) {
            throw new RuntimeException("Email is null or blank.");
        }

        // Busca todos os usuários
        List<UserModel> allUsers = userRepository.findAll();

        // Verifica se já existe algum usuário com o mesmo e-mail
        boolean exists = allUsers.stream().anyMatch(user -> user.getEmail().equalsIgnoreCase(this.userDomain.getEmail()));

        if (exists) {throw new RuntimeException("Email already exists.");}
    }

}
