package com.example.task;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*") 
public class ProductController {
    @Autowired
    private ProductService service;

   @GetMapping("/search")
public List<Product> filter(
    @RequestParam(required = false) String name,
    @RequestParam(required = false) String category,
    @RequestParam(required = false) Double min, // Use 'min' to match HTML
    @RequestParam(required = false) Double max) { // Use 'max' to match HTML
    return service.searchProducts(name, category, min, max);
}
}
