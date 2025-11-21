package guedes.gustavo.ecommerce_fbr.repository;

import guedes.gustavo.ecommerce_fbr.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
}
