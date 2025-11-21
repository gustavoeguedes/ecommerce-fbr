package guedes.gustavo.ecommerce_fbr.repository;

import guedes.gustavo.ecommerce_fbr.entities.TagEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<TagEntity, Long> {
}
