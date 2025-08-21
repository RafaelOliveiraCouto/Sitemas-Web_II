package br.ufop.edu.web.ticket.sales.domains;

import java.time.LocalDateTime;
import java.util.UUID;

import br.ufop.edu.web.ticket.sales.enums.EnumSalesType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaleDomain {
    private UUID id;
    private UUID user_id;
    private EventDomain eventDomain;
    private LocalDateTime saleDate;
    private EnumSalesType salesStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
