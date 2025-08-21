package br.ufop.edu.web.ticket.sales.domains.usecases.sales;

import java.time.LocalDateTime;

import br.ufop.edu.web.ticket.sales.domains.SaleDomain;
import br.ufop.edu.web.ticket.sales.enums.EnumSalesType;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@AllArgsConstructor
public class CreateSaleUseCase {
    private SaleDomain saleDomain;
    
    public void validate() {
        validateSaleDate();
        validateStatus();
    }

    public void validateSaleDate() {
        if (saleDomain.getSaleDate() == null) {
            saleDomain.setSaleDate(LocalDateTime.now());
        }
    }

    public void validateStatus() {
        if (saleDomain.getSalesStatus() == null) {
            saleDomain.setSalesStatus(EnumSalesType.ABERTO);
        }
    }
}
