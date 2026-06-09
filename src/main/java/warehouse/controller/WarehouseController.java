package warehouse.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import warehouse.model.ProductData;
import warehouse.repository.WarehouseRepository;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
public class WarehouseController {

    @Autowired
    private WarehouseRepository repository;

    // POST /product: Fügt ein neues Produkt hinzu
    @PostMapping("/product")
    public ProductData addProduct(@RequestBody ProductData product) {
        return repository.save(product);
    }

    // GET /product: Abrufen aller Produkte
    @GetMapping("/product")
    public List<ProductData> getAllProducts() {
        return repository.findAll();
    }

    // GET /warehouse: Abrufen aller Lagerstandorte
    // Gibt eine Liste der eindeutigen WarehouseIDs zurück
    @GetMapping("/warehouse")
    public Set<String> getAllWarehouses() {
        return repository.findAll().stream()
                .map(ProductData::getWarehouseID)
                .collect(Collectors.toSet());
    }
}