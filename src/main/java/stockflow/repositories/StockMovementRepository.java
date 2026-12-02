package stockflow.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import stockflow.entities.StockMovement;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    public Page<StockMovement> findByProductId(Long productId, Pageable pageable);

}
