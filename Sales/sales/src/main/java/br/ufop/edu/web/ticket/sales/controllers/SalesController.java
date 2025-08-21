package br.ufop.edu.web.ticket.sales.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.ufop.edu.web.ticket.sales.dtos.externals.users.UserDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.CreateSaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.DeleteSaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.SaleDTO;
import br.ufop.edu.web.ticket.sales.dtos.sales.UpdateSaleDTO;
import br.ufop.edu.web.ticket.sales.service.SaleService;
import br.ufop.edu.web.ticket.sales.service.clients.UserServiceClient;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/sales")
public class SalesController {

    private final UserServiceClient userServiceClient;
    private final SaleService saleService;

    // Create ------------------------------------------------------- C
    @PostMapping
    public ResponseEntity<SaleDTO> createSales(@RequestBody CreateSaleDTO createSaleDTO){
        SaleDTO saleDTO = saleService.createSales(createSaleDTO);

        if (saleDTO == null) {return ResponseEntity.badRequest().build();}

        return ResponseEntity.ok(saleDTO);
    }

    // Read --------------------------------------------------------- R
    @GetMapping("/status")
    public ResponseEntity<String> status(){
        return ResponseEntity.ok("Sales service is running.");
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userServiceClient.getAllUsers());
    } 

    @GetMapping
    public ResponseEntity<List<SaleDTO>> gatAllSales(){
        return ResponseEntity.ok(saleService.getAllSales());
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<SaleDTO>> getAllSalesByUser_id(@PathVariable(value = "userId") String id){
        List<SaleDTO> listSaleDTO = saleService.getAllSalesByUser_id(id);
        return ResponseEntity.ok(listSaleDTO);
    }

    @GetMapping("/date/{saleDate}")
    public ResponseEntity<List<SaleDTO>> getAllSalesBySaleDate(@PathVariable(value = "saleDate") String data){
        List<SaleDTO> listSaleDTO = saleService.getAllSalesBySaleDate(data);
        return ResponseEntity.ok(listSaleDTO);
    }

    @GetMapping("/{sales-status}")
    public ResponseEntity<List<SaleDTO>> getAllSalesBySalesStatus(@PathVariable("sales-status") String status){
        List<SaleDTO> listSaleDTO = saleService.getAllSalesBySalesStatus(status);
        return ResponseEntity.ok(listSaleDTO);
    }

    // Update ------------------------------------------------------- U
    @PutMapping()
    public ResponseEntity<SaleDTO> updateSales(@RequestBody UpdateSaleDTO updateSaleDTO){
        SaleDTO saleDTO = saleService.updateSales(updateSaleDTO);

        if (saleDTO == null) {return ResponseEntity.badRequest().build();}

        return ResponseEntity.ok(saleDTO); 
    }

    // Delete ------------------------------------------------------- D
    @DeleteMapping("/remove")
    public ResponseEntity<Object> deleteSale(@RequestBody DeleteSaleDTO deleteSaleDTO){
        saleService.deleteSales(deleteSaleDTO);
        return ResponseEntity.ok("Sale has been deleted.");
    } 
}

// @PostMapping     -> Create   |   C
// @GetMapping      -> Read     |   R
// @PutMapping      -> Upadate  |   U
// @DeleteMapping   -> Delete   |   D
