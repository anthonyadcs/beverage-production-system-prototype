package production_system_prototype.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import production_system_prototype.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}