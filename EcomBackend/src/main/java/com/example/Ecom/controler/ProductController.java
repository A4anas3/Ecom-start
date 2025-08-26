package com.example.Ecom.controler;


import com.example.Ecom.model.Product;
import com.example.Ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService  service;
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProduct(){
        return new ResponseEntity<>(service.getAllProduct(), HttpStatus.ACCEPTED);
    }
    @GetMapping("/product/{id}")

    public ResponseEntity<Product> getProductById(@PathVariable("id") int unique){
        Product product= service.getProductById(unique);
        if(product.getId()!=-1)
               return  new ResponseEntity<>(product,HttpStatus.OK);
        else return  new ResponseEntity<>(product,HttpStatus.NOT_FOUND);
    }



    @PostMapping(value = "/product", consumes = "multipart/form-data")


    public ResponseEntity<?> addProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product savepro = null;
        try {
            savepro = service.addOrUpdateProduct(product,imageFile);
            return  new ResponseEntity<>(savepro,HttpStatus.CREATED);
        } catch (IOException e) {
            return  new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int productId) {
        Product product = service.getProductById(productId);
        if (product.getId() > 0) {
            return new ResponseEntity<>(product.getImageData(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
        @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product updateP = null;
        try{
            updateP = service.addOrUpdateProduct(product,imageFile);
            return new ResponseEntity<>("updated",HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
        }
        @DeleteMapping("/product/{id}")
                public ResponseEntity<String> deleteProduct(@PathVariable int id){
                  Product product = service.getProductById(id);
                  if(product!=null){
                      service.deleteProduct(id);
                      return  new ResponseEntity<>("Deleted",HttpStatus.OK);

                  }else
                      return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

   @GetMapping("/products/search")

     public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        List<Product> products = service.searchProduct(keyword);
       System.out.println("Searching" + keyword);
       return  new ResponseEntity<>(products,HttpStatus.OK);
   }



}


