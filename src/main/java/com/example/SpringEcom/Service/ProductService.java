package com.example.SpringEcom.Service;

import com.example.SpringEcom.Repository.ProductRepository;
import com.example.SpringEcom.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository Repo;
    public List<Product> getAllProducts() {
        return Repo.findAll();
    }


    public Product getProductById(int id) {
        return  Repo.findById(id).orElse(new Product());
    }

    /*public Product addProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return Repo.save(product);
    }*/

    public Product addProduct(Product product)  {

        return Repo.save(product);
    }

    public Product updateProduct(Product product) {
        return Repo.save(product);
    }

    public void deleteProduct(int id) {
        Repo.deleteById(id);
    }
}
