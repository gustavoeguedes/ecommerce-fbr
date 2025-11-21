package guedes.gustavo.ecommerce_fbr.repository;


import guedes.gustavo.ecommerce_fbr.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
}
