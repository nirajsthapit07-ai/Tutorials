package uk.ac.westminste.products_api;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    // Sample data only: there is no customer repository yet.
    public uk.ac.westminste.products_api.Customer getCustomerById(Long id) {
        uk.ac.westminste.products_api.Address address = new uk.ac.westminste.products_api.Address(
                "115 New Cavendish Street", "London", "W1W 6UW");
        return new uk.ac.westminste.products_api.Customer(id, "Ada Lovelace",
                "ada@example.com", address);
    }
}
