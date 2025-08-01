package com.produit.produitservice.controller;

import com.produit.produitservice.model.Produit;
import com.produit.produitservice.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/produits")
@RequiredArgsConstructor
public class ProduitController {
    private final ProduitService produitService;

    @GetMapping("/all")
    public List<Produit> getAllProduits(){
        return produitService.getAllProduits();
    }
    @PostMapping
    public Produit createProduit(@RequestBody Produit produit){
        return produitService.createProduit(produit);
    }
    @GetMapping("{id}")
    public Produit getProduitById(Long id){
    return produitService.getProduitById(id);
    }
    @DeleteMapping("{id}")
    public String deleteProduitById(@PathVariable Long id){
          return produitService.deleteProduitById(id);
    }
    @PutMapping("{id}")
    public Produit editProduit(@PathVariable Long id, @RequestBody Produit produit){
        return produitService.editProduit(id, produit);
    }


}
