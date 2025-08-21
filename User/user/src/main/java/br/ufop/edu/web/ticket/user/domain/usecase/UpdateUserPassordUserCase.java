package br.ufop.edu.web.ticket.user.domain.usecase;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
public class UpdateUserPassordUserCase {

    private String emailModel;
    private String emailPassed;
    private String oldpasswordModel;
    private String oldpasswordPassed;

    public void validate(){
        validateEmail();
        validatePassword();
    }

    private void validateEmail(){
        if (!emailModel.equals(emailPassed)) {throw new RuntimeException("Invalid Email.");}
    }

    private void validatePassword(){
        if (!oldpasswordModel.equals(oldpasswordPassed)) {throw new RuntimeException("Invalid Password.");}
    }
}
