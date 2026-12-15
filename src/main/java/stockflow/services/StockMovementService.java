package stockflow.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import stockflow.dto.StockMovementCreateDTO;
import stockflow.dto.StockMovementResponseDTO;
import stockflow.entities.Product;
import stockflow.entities.StockMovement;
import stockflow.entities.enums.MovementType;
import stockflow.exceptions.InactiveProductException;
import stockflow.repositories.StockMovementRepository;

import java.time.Instant;

@Service
public class StockMovementService {

    private final StockMovementRepository repository;
    private final ProductService productService;

    public StockMovementService(StockMovementRepository repository, ProductService productService) {
        this.repository = repository;
        this.productService = productService;
    }

    @Transactional
    public StockMovementResponseDTO insert(StockMovementCreateDTO dto) {
        Product product = productService.findById(dto.getProductId());

        if(!product.isActive()) {
            throw new InactiveProductException(product.getId());
        }
        if(dto.getType() == MovementType.ENTRY) {
            product.addStock(dto.getQuantity());
        }
        else if(dto.getType() == MovementType.EXIT) {
            product.removeStock(dto.getQuantity());
        }
        StockMovement movement = new StockMovement(null,
                product,
                dto.getType(),
                dto.getQuantity(),
                Instant.now());

        StockMovement savedMovement = repository.save(movement);
        return toDTO(savedMovement);
    }

    public Page<StockMovementResponseDTO> findAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(movement -> toDTO(movement));
    }

    public Page<StockMovementResponseDTO> findByProductId (Long productId, Pageable pageable) {
        return repository.findByProductId(productId, pageable)
                .map(movement -> toDTO(movement));
    }

    private StockMovementResponseDTO toDTO (StockMovement movement){
        return new StockMovementResponseDTO(movement.getId(),
                movement.getProduct().getId(),
                movement.getType(),
                movement.getQuantity(),
                movement.getMoment());
    }
}
