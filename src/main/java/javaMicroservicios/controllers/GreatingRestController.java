package javaMicroservicios.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class GreatingRestController {

    @GetMapping({"/saludo/{name}/edad/{age}"})
    public String greatting(@PathVariable String name, @PathVariable int age){
       return "HOLA " + name.toUpperCase(Locale.ROOT) + "tu edad es: " + age;
    }
}
