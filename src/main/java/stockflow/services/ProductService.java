package stockflow.services;

import org.springframework.stereotype.Service;
import stockflow.dto.ProductCreateDTO;
import stockflow.dto.ProductResponseDTO;
import stockflow.dto.ProductUpdateDTO;
import stockflow.entities.Product;
import stockflow.exceptions.DuplicateSkuException;
import stockflow.exceptions.ProductNotFoundException;
import stockflow.repositories.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<ProductResponseDTO> findAll(Boolean active) {
        if(active == null) {
            return repository.findAll()
                    .stream()
                    .map(product -> toDto(product))
                    .toList();
        }
        return repository.findByActive(active)
                .stream()
                .map(product -> toDto(product))
                .toList();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public ProductResponseDTO insert(ProductCreateDTO dto) {

        if(repository.existsBySku(dto.getSku())) {
            throw new DuplicateSkuException(dto.getSku());
        }
        Product product = new Product(
                null,
                dto.getName(),
                dto.getSku(),
                dto.getPrice(),
                dto.getQuantity()
        );

        Product savedProduct = repository.save(product);
        return toDto(savedProduct);
    }

    public ProductResponseDTO update(Long id, ProductUpdateDTO dto) {
        Product product = findById(id);

        if(repository.existsBySkuAndIdNot(dto.getSku(), id)) {
            throw new DuplicateSkuException(dto.getSku());
        }

        product.setName(dto.getName());
        product.setSku(dto.getSku());
        product.setPrice(dto.getPrice());

        Product savedProduct = repository.save(product);
        return toDto(savedProduct);
    }

    public void deactivate (Long id) {
        Product product = findById(id);
        product.deactivate();

        repository.save(product);
    }

    private ProductResponseDTO toDto(Product product) {
        return new ProductResponseDTO(product.getId(),
                product.getName(),
                product.getSku(),
                product.getPrice(),
                product.getQuantity(),
                product.isActive());
    }

    public ProductResponseDTO findResponseById (Long id) {
        return toDto(findById(id));
    }
}
