package javaMicroservicios.controllers;
import javaMicroservicios.domain.Customer;
import javaMicroservicios.service.CustomerService;
import javaMicroservicios.service.CustomerServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/clientes") // para unificar las rutas//
public class CustomerController {
   /*
   instancia de la clase de logica de negocio usando polimorfismo dinamico
    */

   @Autowired
   private CustomerService customerService;

   //public List<Customer> customers = customerService.getCustomers();

   //end points
   /*
   metodo que devuelve todos los clientes
    */
   //@RequestMapping(method = RequestMethod.GET)  // se usa cualquiera de las 2 depende ya del equipo de desarrollo que prefieren
   @GetMapping
   public ResponseEntity<List<Customer>> getCustomers(){
      System.out.println("Mostrando clientes...");
      return ResponseEntity.ok(customerService.getCustomers());
   }

   /*
   metodo que devuelve solo la info del cliente que especifiques
    */
   //@RequestMapping(value = "/{userName}",method = RequestMethod.GET)
  /* @GetMapping("/{userName}")
   public ResponseEntity<?> getCustomer(@PathVariable String userName){
      for(Customer customer: customers){
         System.out.println("Cliente encontrado!!");
         if(customer.getUserName().equals(userName)) return ResponseEntity.ok(customer);
      }
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Fatal error ---> Cliente no encontrado!! " + userName);
   }*/

   /*
   metodo que agrega clinetes a la lista
    */
   //@RequestMapping(method = RequestMethod.POST)
   @PostMapping
   public ResponseEntity<?> postCliente (@RequestBody Customer customer){
      customerService.postCustomer(customer);
      System.out.println("Se agrego el cliente!!");

     // return ResponseEntity.status(HttpStatus.CREATED).body("Cliente creado exitosamente!! --> " + customer.getName());

      // esta uri te da la url en donde puedes acceder al nuevo recurso agregado desde getMapping
      URI location = ServletUriComponentsBuilder
              .fromCurrentRequest()
              .path("/{userName}")
              .buildAndExpand(customer.getUserName())
              .toUri();
      return ResponseEntity.created(location).body(customer);
   }

   /*
   metodo que actializa clientes
    */
   //@RequestMapping(method = RequestMethod.PUT)
 /*  @PutMapping
   public ResponseEntity<?> putCustomer (@RequestBody Customer customer){
      for (Customer c : customers){
         if(c.getId() == customer.getId()){
            c.setName(customer.getName());
            c.setUserName(customer.getUserName());
            c.setPassword(customer.getPassword());
            return ResponseEntity.noContent().build();
         }
      }
      return ResponseEntity.notFound().build();
   }*/
   /*
   metodo que borra clientes
    */
   //@RequestMapping(value = "/{idCliente}",method = RequestMethod.DELETE)
 /*  @DeleteMapping("/{idCliente}")
   public ResponseEntity<?> deleteCustomer (@PathVariable int idCliente){

      for(Customer customer: customers){
         if(idCliente == customer.getId()){
            customers.remove(customer);
            return ResponseEntity.noContent().build();
         }
      }
      return ResponseEntity.notFound().build();
   }
   //@RequestMapping(method = RequestMethod.PATCH)
   @PatchMapping
   public ResponseEntity<?> patchCustomer (@RequestBody Customer customer){
      for(Customer c:customers){
         if(c.getId() == customer.getId()){
            if(customer.getName() != null){
               c.setName(customer.getName());
            }
            if(customer.getUserName() != null){
               c.setUserName(customer.getUserName());
            }
            if(customer.getPassword() != null){
               c.setPassword(customer.getPassword());
            }
            return ResponseEntity.ok("Cliente modificado exitosamente --> id: " + customer.getId());
         }
      }
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Ciente no encontrado! --> id: " + customer.getId());
   }*/

}
