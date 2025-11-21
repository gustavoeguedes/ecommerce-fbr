package guedes.gustavo.ecommerce_fbr.repository;

import guedes.gustavo.ecommerce_fbr.entities.BillingAddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingAddressRepository extends JpaRepository<BillingAddressEntity, Long> {
}
