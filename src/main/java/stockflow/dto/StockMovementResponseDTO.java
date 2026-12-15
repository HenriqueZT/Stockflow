package stockflow.dto;

import stockflow.entities.enums.MovementType;

import java.time.Instant;

public class StockMovementResponseDTO {

    private Long id;
    private Long productId;
    private MovementType type;
    private Integer quantity;
    private Instant moment;

    public StockMovementResponseDTO() {
    }

    public StockMovementResponseDTO(Long id, Long productId, MovementType type, Integer quantity, Instant moment) {
        this.id = id;
        this.productId = productId;
        this.type = type;
        this.quantity = quantity;
        this.moment = moment;
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public MovementType getType() {
        return type;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Instant getMoment() {
        return moment;
    }
}
