package br.ufop.edu.web.ticket.user.domain.usecase;

import br.ufop.edu.web.ticket.user.domain.UserDomain;
import br.ufop.edu.web.ticket.user.models.UserModel;
import br.ufop.edu.web.ticket.user.repositories.IUserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@AllArgsConstructor
@RequiredArgsConstructor
public class UpdateUserUseCase {
    UserDomain userDomain;
    IUserRepository userRepository;

    public void validate(){
        validadeType();
    }

    public void validadeType(){
        if(this.userDomain.getUserType() == null){
            // busca o userType antigo do usuário existente
            UserModel existingUser = userRepository.findById(userDomain.getId()).orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

            // seta o userType antigo no UserDomain
            this.userDomain.setUserType(existingUser.getUserType());
        }
    }
}
