package com.gulshan.simpleWebApps.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gulshan.simpleWebApps.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

}
