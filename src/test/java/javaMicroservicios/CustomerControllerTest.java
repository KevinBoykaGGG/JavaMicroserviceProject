package javaMicroservicios;

import javaMicroservicios.controllers.CustomerController;
import javaMicroservicios.controllers.GreatingRestController;
import javaMicroservicios.domain.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class CustomerControllerTest {

    private CustomerController customerController;
    private GreatingRestController greatingRestController;

    @BeforeEach
    private void instance(){
        customerController = new CustomerController();
    }


    @Test
    public void testGreetings(){
        String hola = greatingRestController.greatting("Kevin",25);

        assertNotNull(hola);

    }

    @Test
    public void getCustomersTest(){
        ResponseEntity<List<Customer>> customer = customerController.getCustomers();

        assertNotNull(customer);

    }

    @Test
    public void postClienteTest (){
        Customer customer = new Customer(1,"Kevin Nuevo","Knuevo","el elefant is grand");

        ResponseEntity<?> customerEsperado =  customerController.postCliente(customer);

        assertEquals(201,customerEsperado.getStatusCode().value());

    }
/*
    @Test
    public void putClienteTest (){
        Customer customer = new Customer(123,"Kevin Nuevo","Knuevo","el elefant is grand");

        ResponseEntity<?> statusCode = customerController.putCustomer(customer);

        assertEquals(204,statusCode.getStatusCode().value());

    }

    @Test
    public void deleteCustomerTest (){
         ResponseEntity<?> customer = customerController.deleteCustomer(1233);

        assertNotNull(customer);
        assertNotEquals(404,customer.getStatusCode().value());
    }
    @Test
    public void patchCustomerTest (){
        Customer customer = new Customer(123,"freya",null,null);

        //Customer customerEsperado =  customerController.patchCustomer(customer);

        assertNotNull(customer);


    }*/

}
