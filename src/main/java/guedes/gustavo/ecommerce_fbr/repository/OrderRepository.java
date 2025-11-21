package guedes.gustavo.ecommerce_fbr.repository;

import guedes.gustavo.ecommerce_fbr.entities.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

}
