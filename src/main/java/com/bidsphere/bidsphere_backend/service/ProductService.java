package com.bidsphere.bidsphere_backend.service;
import com.bidsphere.bidsphere_backend.dto.ProductRequest;
import com.bidsphere.bidsphere_backend.dto.ProductResponse;
import com.bidsphere.bidsphere_backend.entity.Product;
import com.bidsphere.bidsphere_backend.exception.ProductNotFoundException;
import com.bidsphere.bidsphere_backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    //create
    @PreAuthorize("hasRole('SELLER')")
    public ProductResponse createProduct(ProductRequest request){
        Product product = new Product();
        mapRequestToEntity(request, product);
        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);

    }

    //getall
    @PreAuthorize("hasAnyRole('SELLER', 'BUYER', 'ADMIN')")
    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Product By ID
    @PreAuthorize("hasAnyRole('SELLER', 'BUYER', 'ADMIN')")
    public ProductResponse getProductById(Long id) {

        return mapToResponse(findProduct(id));
    }

    @PreAuthorize("hasRole('SELLER')")
    public ProductResponse updateProduct(
            Long id, ProductRequest request) {

        Product product = findProduct(id);

        mapRequestToEntity(request, product);

        return mapToResponse(productRepository.save(product));
    }

    @PreAuthorize("hasAnyRole('SELLER', 'ADMIN')")
    public void deleteProduct(Long id) {

        productRepository.delete(findProduct(id));
    }

    private Product findProduct(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found: " + id));
    }

    private void mapRequestToEntity(
            ProductRequest request, Product product) {

        product.setName(request.name());
        product.setDescription(request.description());
        product.setCategory(request.category());
        product.setPrice(request.price());
    }
    private ProductResponse mapToResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getPrice()
        );
    }


}
