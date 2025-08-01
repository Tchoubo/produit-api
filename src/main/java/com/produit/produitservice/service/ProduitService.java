package com.produit.produitservice.service;
import com.produit.produitservice.model.Produit;
import com.produit.produitservice.repository.PorduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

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
}
