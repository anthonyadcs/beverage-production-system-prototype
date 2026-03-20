package production_system_prototype.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import production_system_prototype.model.Product;
import production_system_prototype.model.ProductionOrder;

@Repository
public interface ProductionOrderRepository extends JpaRepository<ProductionOrder, Long> {
    boolean existsByProduct(Product product);
}
