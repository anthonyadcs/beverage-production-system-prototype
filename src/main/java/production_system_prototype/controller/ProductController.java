package production_system_prototype.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import production_system_prototype.dto.request.CreateProductDTO;
import production_system_prototype.dto.request.UpdateProductDTO;
import production_system_prototype.dto.response.ProductResponse;
import production_system_prototype.model.enums.LifecycleStatus;
import production_system_prototype.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody @Valid CreateProductDTO createProductDTO){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(createProductDTO));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> listProducts(@RequestParam(required = false) List<LifecycleStatus> status){
        if(status == null || status.isEmpty()){
            status = List.of(LifecycleStatus.ACTIVE);
        }

        return ResponseEntity.ok(productService.getProductsByStatus(status));
    }

    @GetMapping("/{code}")
    public ResponseEntity<ProductResponse> getProductByCode(@PathVariable String code){
        return ResponseEntity.ok(productService.getProductByCode(code));
    }

    @PatchMapping("/{code}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable String code, @RequestBody @Valid UpdateProductDTO updateProductDTO){
        return ResponseEntity.ok(productService.update(code, updateProductDTO));
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String code){
        productService.delete(code);

        return ResponseEntity.noContent().build();
    }

}
