package javaMicroservicios;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CalculoTestConJunit {
    /*
    clase para hacer pruebas random con junit y jupiter 5
     */

    public String concatnar(String a, String b){
        return a.concat(b);
    }

    public int sumar(int a, int b){
        return a + b;
    }

    public Boolean esNegativo(int valor){
        return valor < 0;
    }

    public Object obtenerObjetoNulo(){
        return null;
    }

    public Object obtenerObjeto(){
        return new Object();
    }

    public Object obtenerObjetoNuevo(){
        return new Object();
    }

    public List<String> getNamesList (List<String> array){

        List<String> nombresList = array;
        //nombresList.forEach(nombre -> System.out.println("Hola " + nombre));

        return nombresList;
    }

    public List<Integer> numerosFiltrar(List<Integer> numbers){

        List<Integer> numeros = numbers;

        List<Integer> pares = numeros.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        return pares;
    }

    public int reducirListaSumar (List<Integer> list){
        List<Integer> numeros = list;

        int suma = numeros.stream()
                .reduce(0, (a, b) -> a + b);

        return suma;
    }

    public int nombresConMasDe4Digitos (List<String> names){
        List<String> nombres = names;

        long cantidad = nombres.stream()
                .filter(n -> n.length() > 4)
                .count();

        return (int) cantidad;
       // System.out.println("Nombres con más de 4 letras: " + cantidad);
    }

    public List<String> namesPrint (List<String> nombresList){
        List<String> nombres = nombresList;

        //nombres.forEach(System.out::println);
        return nombres;
    }


}
