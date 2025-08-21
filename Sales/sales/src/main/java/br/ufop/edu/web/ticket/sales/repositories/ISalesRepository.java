package br.ufop.edu.web.ticket.sales.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.ufop.edu.web.ticket.sales.models.SalesModel;
import feign.Param;

import br.ufop.edu.web.ticket.sales.enums.EnumSalesType;



public interface ISalesRepository extends JpaRepository<SalesModel, UUID>{

    List<SalesModel> findByUserId(UUID userId);
    List<SalesModel> findBySalesStatus(EnumSalesType salesStatus);
    @Query(value = "SELECT * FROM sales s WHERE TO_CHAR(s.sale_date, 'DD-MM-YYYY') = :saleDate", nativeQuery = true)
    List<SalesModel> findAllBySaleDateAsString(@Param("saleDate") String saleDate);
    
}
