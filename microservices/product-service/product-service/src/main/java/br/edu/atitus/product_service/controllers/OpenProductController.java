package br.edu.atitus.product_service.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.ResponseEntity;

import br.edu.atitus.product_service.entities.ProductEntity;
import br.edu.atitus.product_service.repositories.ProductRepository;

@RestController
@RequestMapping("products")
public class OpenProductController {

    private final ProductRepository respository;

    public OpenProductController(ProductRepository respository) {
        super();
        this.respository = respository;
    }

    @Value("${server.port}")
    private int serverPort;

    @GetMapping("/{idProduct}/{targetCurrency}")
    public ResponseEntity<ProductEntity> gerProduct(
            @PathVariable Long idProduct,
            @PathVariable String targetCurrency
    ) throws Exception {

        ProductEntity product = respository.findById(idProduct)
                .orElseThrow(() -> new Exception("Product not found"));

        product.setEnviroment("Product-Service running on port: " + serverPort);
        product.setConvertedPrice(product.getPrice());
        return ResponseEntity.ok(product);
    }
}