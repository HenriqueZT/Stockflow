package stockflow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stockflow.entities.StockMovement;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    public List<StockMovement> findByProductId(Long productId);

}
