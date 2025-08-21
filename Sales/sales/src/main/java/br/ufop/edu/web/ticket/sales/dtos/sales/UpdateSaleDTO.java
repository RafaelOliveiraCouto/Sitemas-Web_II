package br.ufop.edu.web.ticket.sales.dtos.sales;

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
public class UpdateSaleDTO {
    private UUID id;
    private UUID userId;
    private UUID eventId;
    private LocalDateTime saleDate;
    private EnumSalesType salesStatus;
}
