package org.jrae.system;

import java.util.Scanner;
import org.jrae.view.Vista;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
        Vista vista = new Vista();
        vista.menuPrincipal(nombre);
    }
}