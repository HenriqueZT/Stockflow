package stockflow.controllers;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import stockflow.dto.StockMovementCreateDTO;
import stockflow.dto.StockMovementResponseDTO;
import stockflow.services.StockMovementService;

@RestController
@RequestMapping("/stock-movements")
public class StockMovementController {

    private final StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StockMovementResponseDTO insert(@Valid @RequestBody StockMovementCreateDTO dto) {
        return service.insert(dto);
    }

    @GetMapping
    public Page<StockMovementResponseDTO> findAll(Pageable pageable){
        return service.findAll(pageable);
    }

    @GetMapping("/product/{productId}")
    public Page<StockMovementResponseDTO> findByProductId(@PathVariable("productId") Long productId, Pageable pageable) {
        return service.findByProductId(productId, pageable);
    }
}
