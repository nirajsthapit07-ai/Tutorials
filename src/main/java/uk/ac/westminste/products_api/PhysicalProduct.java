// A PhysicalProduct IS-A Product because it has an id, name and price like every item the shop sells.
// A ShoppingCart would NOT pass this test: it HAS products, it is not itself a product.
package uk.ac.westminste.products_api;

public class PhysicalProduct extends Product {
    private double weightKg;
    private String dimensions;

    public PhysicalProduct() {
    }

    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}