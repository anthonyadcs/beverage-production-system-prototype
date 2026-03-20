package production_system_prototype.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import production_system_prototype.dto.CreateProductDTO;
import production_system_prototype.dto.ProductResponse;
import production_system_prototype.service.ProductService;

@RestController
@RequestMapping("products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> productResponse(@RequestBody CreateProductDTO createProductDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(createProductDTO));
    }
}
