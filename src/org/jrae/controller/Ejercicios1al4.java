package org.jrae.controller;

public class Ejercicios1al4 {
    public void parEImpar(int numero) {
        if (numero == 0) {
            System.out.println("Cero no es par ni impar");
        } else if (numero % 2 == 0) System.out.println(numero + " es par");
        else {
            System.out.println(numero + " es impar");
        }
    }

    public void primoONoPrimo(int numero) {
        if (numero == 0) {
            System.out.println(numero + " no es primo");
        }
        if (numero == 1) {
            System.out.println(numero + " es primo");
        }
        int contador = 1;
        if (numero % 1 == 0) {
            while (numero % contador == 0) {
                if (contador == numero) {
                    System.out.println("Es primo");
                } else {
                    contador += 1;
                }
            }
        }
    }

    public void adivinanza(int numero, int random) {
    }
    public void gradosCelsius(){

    }
    public void gradosFarenheit(){

    }
}
