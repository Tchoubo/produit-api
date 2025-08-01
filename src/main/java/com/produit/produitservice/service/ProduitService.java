package com.produit.produitservice.service;
import com.produit.produitservice.exceptions.ProduitNotFoundException;
import com.produit.produitservice.model.Produit;
import com.produit.produitservice.repository.PorduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final PorduitRepository porduitRepository;

    public List<Produit> getAllProduits() {
        return porduitRepository.findAll();
    }

    public Produit createProduit(Produit produit) {
        return porduitRepository.save(produit);
    }

    public Produit getProduitById(Long id) {
        Optional<Produit> optionalProduit= porduitRepository.findById(id);
        if(optionalProduit.isEmpty()){
            throw new ProduitNotFoundException("Produit not found");
        }
        return optionalProduit.get();
    }

    public String deleteProduitById(Long id) {
        Optional<Produit> optionalProduit = porduitRepository.findById(id);
        if(optionalProduit.isEmpty()){
            throw new ProduitNotFoundException("Produit not found");
        }
        porduitRepository.delete(optionalProduit.get());
        return "Produit supprimé avec succès";
    }

    public Produit editProduit(Long id, Produit produit) {
        Optional<Produit> optionalProduit = porduitRepository.findById(id);
        if(optionalProduit.isEmpty()){
            throw new ProduitNotFoundException("Produit not found");
        }
        Produit produitAModifier = optionalProduit.get();
        produitAModifier.setName(produit.getName());
        produitAModifier.setPrice(produit.getPrice());

        return porduitRepository.save(produitAModifier);

    }
}
