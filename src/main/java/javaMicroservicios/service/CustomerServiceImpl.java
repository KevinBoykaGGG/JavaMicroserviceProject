package javaMicroservicios.service;

import javaMicroservicios.domain.Customer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@ConditionalOnProperty(name = "service.customers", havingValue = "list")
public class CustomerServiceImpl implements CustomerService {
    private List<Customer> customers = new ArrayList<>(Arrays.asList(
            new Customer(123,"Kevin Boyka","KevBoyka","nosexd"),
            new Customer(456,"Kevin Alexis","kalexis","LA MISMA XD"),
            new Customer(232,"Alexis Najera","anajera","holaxd0"),
            new Customer(332,"Kevin Najera","knajera","oldxd")

    ));

    @Override
    public List<Customer> getCustomers (){
        return customers;
    }
    @Override
    public Customer postCustomer (Customer customer){
        customers.add(customer);
        return customer;
    }
}
