package com.example.demo1.cont;


import com.example.demo1.dao.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo1.repo.ProductRepo;

import java.util.List;

@RestController
public class ProductRestController {

    @Autowired
    private ProductRepo repo;

    @GetMapping(value = "/products" , consumes = "application/json")
    public ResponseEntity<List<Product>> displayProducts(){
        List<Product> products = repo.findAll();

        return new ResponseEntity<>(products, HttpStatus.CREATED);
    }

    @PostMapping("/new/product")
    public ResponseEntity<String> addProduct(@RequestBody Product product){
         repo.save(product);
      String s = "success";

        return new ResponseEntity<>(s, HttpStatus.OK);
    }
}
