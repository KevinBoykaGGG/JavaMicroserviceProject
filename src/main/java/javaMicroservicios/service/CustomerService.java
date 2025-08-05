package javaMicroservicios.service;

import javaMicroservicios.domain.Customer;

import java.util.List;

public interface CustomerService {
    public List<Customer> getCustomers ();
    public Customer postCustomer (Customer customer);
}
