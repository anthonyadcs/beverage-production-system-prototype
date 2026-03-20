package production_system_prototype.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import production_system_prototype.dto.CreateProductDTO;
import production_system_prototype.dto.ProductResponse;
import production_system_prototype.dto.UpdateProductDTO;
import production_system_prototype.model.Product;
import production_system_prototype.model.enums.LifecycleStatus;
import production_system_prototype.repository.ProductRepository;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public ProductResponse create(CreateProductDTO dto) {
        String productCode = null;

        int codeGeneratorAttempts = 0;
        while (codeGeneratorAttempts < 5) {
            String code = "PDT" + "-" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "-" + CodeGenerator.generateRandomCode();

            if (productRepository.findByCode(code).isEmpty()) {
                productCode = code;
                break;
            }

            codeGeneratorAttempts++;
        }

        if (productCode == null) {
            throw new RuntimeException("Não foi possível gerar um código único para o produto. Tente novamente");
        }

        Product product = new Product(productCode);

        product.setName(dto.name());
        product.setUnit(dto.unit());
        product.setDescription(dto.description());

        Product savedProduct = productRepository.save(product);

        return ProductResponse.fromEntity(savedProduct);
    }

    @Transactional
    public void update(String code, UpdateProductDTO dto){
        Product product = productRepository.findByCodeAndLifecycleStatus(code, LifecycleStatus.ACTIVE).orElseThrow(
                        () -> new RuntimeException(String.format(
                                "Produto de código \"%s\" não encontrado ou com ciclo de vida inativo ou finalizado e sem possibilidade de ser " +
                                        "atualizado.",
                                code
                            )
                        )
                );

        if(dto.isEmpty()){
            throw new RuntimeException("Nenhum dado fornecido para atualização.");
        }

        product.update(dto);
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new RuntimeException(String.format("Produto de id \"%d\" não encontrado.", id))
        );

        return ProductResponse.fromEntity(product);
    }

    public ProductResponse getProductByCode(String code) {
        Product product = productRepository.findByCode(code).orElseThrow(
                () -> new RuntimeException(String.format("Produto de código \"%s\" não encontrado.", code))
        );

        return ProductResponse.fromEntity(product);
    }

    public List<ProductResponse> getAllProducts() {
        List<ProductResponse> productResponses =new ArrayList<>();

        List<Product> foundProducts = productRepository.findAll(
                Sort.by("name").ascending()
                        .and(Sort.by("code").ascending())
        );

        for(Product product : foundProducts){
            productResponses.add(ProductResponse.fromEntity(product));
        }

        return productResponses;
    }
}
