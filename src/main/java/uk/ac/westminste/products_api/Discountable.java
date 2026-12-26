package uk.ac.westminste.products_api;

public interface Discountable {
    void applyDiscount(double rate);
    double getDiscountedPrice();
}