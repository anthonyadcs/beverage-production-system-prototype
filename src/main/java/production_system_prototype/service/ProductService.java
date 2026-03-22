package production_system_prototype.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import production_system_prototype.dto.request.CreateProductDTO;
import production_system_prototype.dto.response.ProductResponse;
import production_system_prototype.dto.request.UpdateProductDTO;
import production_system_prototype.exception.InvalidResourceStateException;
import production_system_prototype.exception.ProductNotFoundException;
import production_system_prototype.model.Product;
import production_system_prototype.model.enums.LifecycleStatus;
import production_system_prototype.repository.ProductRepository;
import production_system_prototype.repository.ProductionOrderRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductionOrderRepository productionOrderRepository;

    @Transactional
    public ProductResponse create(CreateProductDTO dto) {
        String code;
        do {
            code = CodeGenerator.generateRandomCode("PDT");
        } while (productRepository.existsByCode(code));

        Product product = new Product(code, dto);

        productRepository.save(product);

        return ProductResponse.fromEntity(product);
    }

    @Transactional
    public ProductResponse update(String code, UpdateProductDTO dto) {
        Product product = productRepository.findByCode(code).orElseThrow(
                () -> new ProductNotFoundException("Product", "código", code)
        );

        LifecycleStatus productLifecycleStatus = product.getLifecycleStatus();
        if (!productLifecycleStatus.isActive()) {
            throw new InvalidResourceStateException("Apenas produtos com ciclo de vida ativo podem ser atualizados.");
        }

        product.update(dto);

        return ProductResponse.fromEntity(product);
    }

    @Transactional
    public void delete(String code){
        Product product = productRepository.findByCodeAndLifecycleStatus(code, LifecycleStatus.ACTIVE).orElseThrow(
                () -> new RuntimeException(String.format("Produto de código \"%s\" não encontrado ou com ciclo de vida inativo ou finalizado.", code))
        );

        if(productionOrderRepository.existsByProduct(product)){
            throw new RuntimeException(
                    "Produto de código \"%s\" possui ordens de produção associados à ele e não pode ser removido para preservar histórico do sistema."
            );
        }

        product.delete();
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(
                () -> new RuntimeException(String.format("Produto de id \"%d\" não encontrado.", id))
        );

        return ProductResponse.fromEntity(product);
    }

    public ProductResponse getProductByCode(String code) {
        Product product = productRepository.findByCode(code).orElseThrow(
                () -> new ProductNotFoundException("Produto", "código", code)
        );

        return ProductResponse.fromEntity(product);
    }

    public List<ProductResponse> getProductsByStatus(List<LifecycleStatus> productsStatus) {
        List<ProductResponse> productResponses = new ArrayList<>();

        List<Product> foundProducts = productRepository.findAllByLifecycleStatusIn(productsStatus);

        for (Product product : foundProducts) {
            productResponses.add(ProductResponse.fromEntity(product));
        }

        return productResponses;
    }
}
