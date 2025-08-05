package javaMicroservicios;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CalculoTest {

    private CalculoTestConJunit calculoTestConJunit;

    @BeforeEach
    public void instancia(){
        this.calculoTestConJunit = new CalculoTestConJunit();
    }

    @Test
    public void testConcatenar(){
        String a = "hola";
        String b = " Mundo";
        String resultadoEsperado = "hola Mundo";
        String result = calculoTestConJunit.concatnar(a,b);
        assertEquals(result,resultadoEsperado);

    }
    @Test
    public void testSumar(){
        int a = 5;
        int b = 5;
        int resultadoEsperado = 10;
        int resultado = calculoTestConJunit.sumar(a,b);

        assertEquals(resultado,resultadoEsperado);
    }

    @Test
    public void testNegativo(){
        int valor = -11110;
        assertTrue(calculoTestConJunit.esNegativo(valor));
    }

    @Test
    public void testObjetoNulo(){
        System.out.println("-------> obtener un objeto nulo <-------");

        assertNull(calculoTestConJunit.obtenerObjetoNulo());
    }

    @Test
    public void testObjeto(){
        System.out.println("-------> obtener un objeto<-------");

        assertNotNull(calculoTestConJunit.obtenerObjeto());
    }

    @Test
    public void testObjetoMismoObjeto(){
        System.out.println("-------> comparar objetos <-------");
        Object ob1 = calculoTestConJunit.obtenerObjetoNuevo();
        Object ob2 = ob1;

        assertSame(ob1,ob2);
    }

    @Test
    public void testNombesLamda(){

        List<String> names = new ArrayList<>();
        names.add("Kevin");
        names.add("Alexis");
        names.add("Najera");

        names.forEach(name-> System.out.println("HOLA--> " + name));

        assertSame(names,calculoTestConJunit.getNamesList(names));

    }
    @Test
    public void testNumerosPares(){

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4);


        List<Integer> resultado = calculoTestConJunit.numerosFiltrar(numeros);

        assertNotNull(resultado);

    }

    @Test
    public void testReducirListaSuma(){

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4);

        int suma = 10;

        int resultado = calculoTestConJunit.reducirListaSumar(numeros);

        assertEquals(suma,resultado);


    }
    @Test
    public void testNombresConMasDe4Letras (){
        List<String> nombres = Arrays.asList("Kevin","freya","jolie","ijbiñij");

        int expected = calculoTestConJunit.nombresConMasDe4Digitos(nombres);

        assertEquals(expected,4);

    }

    @Test
    public void testPrintNames (){

        List<String> nombres = Arrays.asList("kevin","Alexis","Freya");

        List<String> esperado = calculoTestConJunit.getNamesList(nombres);

        esperado.forEach(System.out::println);

        assertEquals(nombres,esperado);

    }



}
