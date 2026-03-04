package com.klu;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {
  @Autowired
  ProductRepo repo;
  
  @GetMapping("/category/{category}")
  public List<Product> displaybycategory(@PathVariable String category){
    return repo.findByCategory(category);
  }
  @GetMapping("category/{category}/price/{price}")
  public List<Product> displaybycategoryprice(
      @PathVariable String category,
      @PathVariable double price){
    
    return repo.findByCategoryAndPriceGreaterThan(category, price);
  }
//countby category
  @GetMapping("/count/{category}")
  public long countbycategory(@PathVariable String category) {
    return repo.countByCategory(category);
  }
   
  
  //delete by name
  
  @DeleteMapping("/delete")
  public String deletebyname(@RequestParam String name){
     repo.deleteByName(name);
     
     return "delete success";
  }
}