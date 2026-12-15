package stockflow.controllers;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import stockflow.dto.ProductCreateDTO;
import stockflow.dto.ProductResponseDTO;
import stockflow.dto.ProductUpdateDTO;
import stockflow.entities.Product;
import stockflow.services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductResponseDTO> findAll(@RequestParam(name = "active", required = false) Boolean active) {
        return service.findAll(active);
    }

    @GetMapping("/{id}")
    public ProductResponseDTO findById(@PathVariable("id") Long id) {
        return service.findResponseById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDTO insert(@Valid @RequestBody ProductCreateDTO dto) {
        return service.insert(dto);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO update(@PathVariable("id") Long id, @Valid @RequestBody ProductUpdateDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable("id") Long id) {
        service.deactivate(id);
    }
}
