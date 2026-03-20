package production_system_prototype.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import production_system_prototype.model.Product;
import production_system_prototype.model.enums.LifecycleStatus;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByCode(String code);
    Optional<Product> findByCodeAndLifecycleStatus(String code, LifecycleStatus lifecycleStatus);
    boolean existsByCode(String code);
}