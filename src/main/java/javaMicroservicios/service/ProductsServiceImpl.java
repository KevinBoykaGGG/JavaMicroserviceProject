package javaMicroservicios.service;

import javaMicroservicios.domain.Product;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//bean service que sera manejado por el contenedor de IoC de spring
@Lazy
@Service
@ConditionalOnProperty(name = "service.products", havingValue = "list")
public class ProductsServiceImpl implements ProductService {

    List<Product> productList = new ArrayList<>(Arrays.asList(
            new Product(1,"Xbox",499.00,100),
            new Product(2,"Play Station 5",799.99,300),
            new Product(3,"Tablet Galaxy a9",2999.99,1500),
            new Product(4,"Nintendo Switch 2", 599.99,150)
    ));

    @Override
    public List<Product> getProductList (){
        return productList;
    }

}
