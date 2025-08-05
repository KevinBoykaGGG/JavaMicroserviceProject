package javaMicroservicios.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javaMicroservicios.domain.Customer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;


@Service
@ConditionalOnProperty(name = "service.customers", havingValue = "json")
public class CustomersServiceJSONImpl implements CustomerService{

    /*
    metodo que trae los clientes desde un archivo json
     */
    @Override
    public List<Customer> getCustomers() {
        List<Customer> customerList;
        try {
            customerList = new ObjectMapper()
                    .readValue(this.getClass().getResourceAsStream("/customers.json"), //donde esta el archivo
                            new TypeReference<List<Customer>>(){}); // donde deposito los datos deserializados
            return customerList;
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
    @Override
    public Customer postCustomer (Customer customer){
        List<Customer> customerList;
        try {
            customerList = new ObjectMapper()
                    .readValue(this.getClass().getResourceAsStream("/customers.json"), //donde esta el archivo
                            new TypeReference<List<Customer>>(){}); // donde deposito los datos deserializados
            customerList.add(customer);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
        return customer;
    }
}
