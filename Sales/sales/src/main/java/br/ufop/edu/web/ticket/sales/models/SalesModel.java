package br.ufop.edu.web.ticket.sales.models;

import java.time.LocalDateTime;
import java.util.UUID;

import br.ufop.edu.web.ticket.sales.enums.EnumSalesType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity                     // Entidade de Persistencia que o JPA ira tratar
@Table(name = "sales")      // Será criado na BD essa tabela

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalesModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private EventsModel eventsModel;

    @Column(nullable = false)
    private LocalDateTime saleDate;
    
    @Column(nullable = false)
    private EnumSalesType salesStatus;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void AfterGravar(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
        public void AfterAtualizar(){
        this.updatedAt = LocalDateTime.now();
    }
}
