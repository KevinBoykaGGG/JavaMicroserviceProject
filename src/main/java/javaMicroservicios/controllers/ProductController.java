package javaMicroservicios.controllers;

import javaMicroservicios.configurations.ExternalizeConfigurations;
import javaMicroservicios.domain.Product;
import javaMicroservicios.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    /*
    instancia de la clase de logica de negocio usando polimorfismo dinamico
     */
    //ProductService productsService = new ProductsServiceImpl();

    //inyeccion de dependencia del bean de servicio


    @Autowired // nos indica que una dependecia debe ser inyectada automaticamente en este caso la del servicio producto
    @Lazy
    private ProductService productService;

    @Autowired
    private ExternalizeConfigurations externalizeConfigurations;


    //end points
    /*
    metodo que devuelve todos los prodctos
     */
    @GetMapping
    public ResponseEntity<?> getProducts (){

        //para mostrar la configuracion de la app en local
        System.out.println(externalizeConfigurations.toString());

        List<Product> productList = productService.getProductList();

        return ResponseEntity.ok(productList);
    }
}
