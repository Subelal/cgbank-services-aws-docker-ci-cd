package com.cg.cgbank.contoller;

import com.cg.cgbank.model.Product;
import com.cg.cgbank.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;



    // find the product by its id;

    @GetMapping("products/id/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") String id) {

        Product product = new Product(id,"AAA",20.0);

        return new ResponseEntity<>(product, HttpStatus.OK);

    }

    @GetMapping("products/name/{name}")
    public ResponseEntity<List<Product>> getProductByName(@PathVariable("name") String name) {
        List<Product> productByName = productService.getProductByName(name);

        return new ResponseEntity<>(productByName,HttpStatus.OK);
    }

    @GetMapping("products/rewards")
    public ResponseEntity<Map<String, List<?>>>  getRewards(
         @RequestParam   Integer percent,
         @RequestParam   String productA,
         @RequestParam   String productB,
         @RequestParam   Double discountPercent) {

        Map<String, List<?>> rewardWith = productService.getRewardWith(percent, productA, productB, discountPercent);
      return new ResponseEntity<>(rewardWith, HttpStatus.OK);
    }

    @GetMapping("products/all")
    public ResponseEntity<Map<String, List<?>>> getAllStudentAndProduct() {
        Map<String, List<?>> allStudentAndProduct = productService.getAllStudentAndProduct();
        return new ResponseEntity<>(allStudentAndProduct, HttpStatus.OK);
    }

}
