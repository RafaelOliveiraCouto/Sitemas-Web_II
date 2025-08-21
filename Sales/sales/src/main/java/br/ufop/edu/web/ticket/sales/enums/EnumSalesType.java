package br.ufop.edu.web.ticket.sales.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EnumSalesType {

    // ABERTO 
    // PAGO 
    // CANCELADO 
    // ESTORNADO
    // OUTROS

    ABERTO(1, "aberto"),
    PAGO(2, "pago"),
    CANCELADO(3, "cancelado"),
    ESTORNADO(4, "estornado"),
    OUTROS(5, "outros");

    private Integer id;
    private String description;
    
}
