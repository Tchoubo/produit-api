package com.produit.produitservice.repository;

import com.produit.produitservice.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PorduitRepository extends JpaRepository<Produit, Long> {

}
