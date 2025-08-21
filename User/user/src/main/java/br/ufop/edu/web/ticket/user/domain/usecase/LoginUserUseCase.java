package br.ufop.edu.web.ticket.user.domain.usecase;

import java.util.List;

import br.ufop.edu.web.ticket.user.domain.UserDomain;
import br.ufop.edu.web.ticket.user.models.UserModel;
import br.ufop.edu.web.ticket.user.repositories.IUserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
public class LoginUserUseCase {
    UserDomain userDomain;
    IUserRepository userRepository;

    public void validate(){
        validateLogin();
    }

    private void validateLogin(){
        // Busca todos os usuários
        List<UserModel> allUsers = userRepository.findAll();

        // Procura o usuário com o mesmo e-mail
        UserModel existingUser = allUsers.stream()
                .filter(u -> u.getEmail().equals(userDomain.getEmail()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // Compara a senha
        if (!existingUser.getPassword().equals(userDomain.getPassword())) {
            throw new RuntimeException("Senha incorreta");
        }
    }
}
