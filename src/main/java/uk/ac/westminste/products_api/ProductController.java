package uk.ac.westminste.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Get all products",
            description = "Returns every product in the catalogue with status 200.")
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(summary = "Add a new digital product",
            description = "Creates a digital product and responds 201 Created. A negative price or unreadable JSON gives 400.")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/products/digital")
    public Product addDigitalProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    @Operation(summary = "Get a product by ID",
            description = "Returns one product. Responds 404 Not Found if no product has this id.")
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @Operation(summary = "Get a summary of each product",
            description = "Returns one text summary per product, worded according to its type.")
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }

    // Temporary: Jackson cannot build an abstract Product from JSON.
    @Operation(summary = "Add a new product",
            description = "Creates a digital product and responds 201 Created. A negative price or unreadable JSON gives 400.")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/products")
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }
    @Operation(summary = "Delete a product by ID",
            description = "Removes the product and responds 204 No Content. Responds 404 Not Found if the id does not exist.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
    @Operation(summary = "Search products by name",
            description = "Returns products whose name contains the given text (case sensitive). The list may be empty.")
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }
}