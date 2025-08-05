package javaMicroservicios.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldRestController {

    @GetMapping({"/helloWorld", "/hola", "/test"})
    public String helloWorld(){
        System.out.println("Solicitud ejecutada");
        return "Hola desde rest controller";
    }

}
