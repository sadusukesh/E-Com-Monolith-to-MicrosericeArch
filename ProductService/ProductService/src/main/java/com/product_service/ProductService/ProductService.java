package com.product_service.ProductService;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service

public class ProductService {
 private final ProductRepository productRepository;
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product p=new Product();
        updateProductFromRequest(p,productRequest);
        Product savedProduct= productRepository.save(p);
        return mapToProductResponse(savedProduct);


    }

    private ProductResponse mapToProductResponse(Product savedProduct) {

        ProductResponse response=new ProductResponse();
        response.setId(savedProduct.getId());
        response.setName(savedProduct.getName());
        response.setDescription(savedProduct.getDescription());
        response.setStockQuantity(savedProduct.getStockQuantity());
        response.setPrice(savedProduct.getPrice());

        return response;


    }
   // @Transactional(readOnly=true)
    @Cacheable(value = "products",key = "#id")
    public Optional<ProductResponse> getProductById(Long id){
            return productRepository.findById(id).map(this::mapToProductResponse);
    }


    private void updateProductFromRequest(Product p, ProductRequest productRequest) {
      p.setName(productRequest.getName());
      p.setDescription(productRequest.getDescription());
      p.setStockQuantity(productRequest.getStockQuantity());
      p.setPrice(productRequest.getPrice());
    }


    @CacheEvict(value = "products",key = "#id")
    public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
     return productRepository.findById(id).map(existingproduct ->{
          updateProductFromRequest(existingproduct,productRequest);
         Product savedproduct= productRepository.save(existingproduct);
          return mapToProductResponse(savedproduct);
      });

    }

    @CacheEvict(value = "products",key = "#id")
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Transactional
    @CacheEvict(value = "products",key = "#id")
    public boolean reduceStock(Long id,int quantity){
        if(quantity<0){
            return  false;
        }
        return productRepository.findById(id).map(product ->
        {Integer currentStock=product.getStockQuantity();
        product.setStockQuantity(currentStock-quantity);
        productRepository.save(product);
        return true;
        }

        ).orElse(false);
    }

    public List<ProductResponse> searchProduct(String keyword){
       return productRepository.searchProduct(keyword).stream()
               .map(this::mapToProductResponse)
               .toList()    ;

    }


}
