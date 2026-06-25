package com.example.demo1.repo;

import com.example.demo1.dao.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product,Integer> {
}
