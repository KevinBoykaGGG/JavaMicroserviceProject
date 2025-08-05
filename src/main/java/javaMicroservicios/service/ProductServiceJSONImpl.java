package javaMicroservicios.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import javaMicroservicios.domain.Product;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Lazy
@Service
@ConditionalOnProperty(name = "service.products", havingValue = "json")
public class ProductServiceJSONImpl implements ProductService{

    @Override
    public List<Product> getProductList() {
        List<Product> productList;
        try{
            productList = new ObjectMapper()
                    .readValue(this.getClass().getResourceAsStream("/products.json"), //de que archivo sacare los datos
                            new TypeReference<List<Product>>() {});  // en donde voy a depositar los datos deserializados

            return productList;
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }
}
