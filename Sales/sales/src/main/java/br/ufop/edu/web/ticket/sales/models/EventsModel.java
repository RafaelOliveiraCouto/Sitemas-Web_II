package br.ufop.edu.web.ticket.sales.models;

import java.time.LocalDateTime;
import java.util.UUID;


import br.ufop.edu.web.ticket.sales.enums.EnumEventsType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity                     // Entidade de Persistencia que o JPA ira tratar
@Table(name = "evets")      // Será criado na BD essa tabela

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventsModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private EnumEventsType eventsType;

    @Column(nullable = false)
    private LocalDateTime date;
    @Column(nullable = false)
    private LocalDateTime startSales;
    @Column(nullable = false)
    private LocalDateTime endSales;

    @Column(nullable = false)
    private float price;
    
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
