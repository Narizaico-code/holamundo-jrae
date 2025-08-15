package org.jrae.view;
import org.jrae.controller.Ejercicios1al4;

import java.util.Random;
import java.util.Scanner;

public class Vista {
    public void menuPrincipal(String nombre){
        Ejercicios1al4 ejercicios = new Ejercicios1al4();
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int opcion;
        do {
            System.out.println("Hola " + nombre + " seleccione una opcion: \n1. Par o impar\n2. Primo o no primo\n");
            opcion = scanner.nextInt();

            switch(opcion){
                case 1:
                    System.out.println(nombre + " ingrese un numero para comprobar si es par o impar");
                    ejercicios.parEImpar(scanner.nextInt());
                    break;
                case 2:
                    System.out.println(nombre + " ingrese un numero para comprobar si es primo o ño");
                    ejercicios.primoONoPrimo(scanner.nextInt());
                    break;
                case 4:
                    System.out.println(nombre + "1. Farenheit a Celsius\n2. Celsius a Farenheit");
                    switch (scanner.nextInt()){
                        case 1:
                    }
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Elija 1-5");
                    break;
            }
        }while(opcion != 5);
    }
}
