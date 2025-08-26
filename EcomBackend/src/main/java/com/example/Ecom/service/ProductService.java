package com.example.Ecom.service;

import com.example.Ecom.Repo.ProductRepo;
import com.example.Ecom.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo productrepo;
    public List<Product> getAllProduct(){
         return productrepo.findAll();
    }

    public Product getProductById(int unique) {
        return productrepo.findById(unique).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return productrepo.save(product);
    }

    public void deleteProduct(int id) {
        productrepo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return  productrepo.searchProduct(keyword);
    }

}
