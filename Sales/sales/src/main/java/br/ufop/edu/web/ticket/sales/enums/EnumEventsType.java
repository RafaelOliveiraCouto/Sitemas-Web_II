package br.ufop.edu.web.ticket.sales.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum EnumEventsType {

    // PALESTRA 
    // SHOW
    // TEATRO
    // OUTROS 

    PALESTRA(1,"palestra"),
    SHOW(2,"show"),
    TEATRO(3,"teatro"),
    OUTROS(4,"outros");

    private Integer id;
    private String description;
}
