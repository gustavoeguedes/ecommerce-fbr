package guedes.gustavo.ecommerce_fbr.repository;

import guedes.gustavo.ecommerce_fbr.entities.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItemEntity, OrderItemEntity> {
}
