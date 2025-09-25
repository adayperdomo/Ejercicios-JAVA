package com.mycompany.cuenta;

import java.util.Scanner;

public class Cuenta {
  
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tu nombre: ");
        
        String nombre = sc.nextLine();
        
        System.out.println("Bienvenido a tu cuenta de Banco " + nombre + ", Pedro Sánchez te ha dado una ayuda de 1500$");     
      
        double saldo = 1500;
      
        while (true) {
            System.out.println("\nElija una opcion: \n 1. Ingresar dinero \n 2. Retirar dinero \n 3. Consultar saldo \n 4. Salir");
            int opc = sc.nextInt();
        
            if (opc == 1) {
                System.out.println("Introduzca la cantidad a ingresar: ");
                double cantidad = sc.nextDouble();
                
                if (cantidad < 0) {
                    System.out.println("No puedes ingresar dinero en negativo");
                } else if (cantidad == 0) {
                    System.out.println("No puedes ingresar 0 euros");
                } else {
                    saldo += cantidad; // Actualizamos el saldo
                    System.out.println("Has ingresado " + cantidad + "€");
                    System.out.println("Tu saldo actual es: " + saldo + "€");
                }
        
            } else if (opc == 2) {
                System.out.println("Introduzca la cantidad a retirar: ");
                double cantidad = sc.nextDouble();
                
                if (cantidad < 0) {
                    System.out.println("No puedes retirar dinero en negativo");
                } else if (cantidad == 0) {
                    System.out.println("No puedes retirar 0 euros");
                } else if (cantidad > saldo) {
                    System.out.println("No tienes suficiente saldo para retirar esa cantidad");
                } else {
                    saldo -= cantidad; // Actualizamos el saldo
                    System.out.println("Has retirado " + cantidad + "€");
                    System.out.println("Tu saldo actual es: " + saldo + "€");
                }
                
            } else if (opc == 3) {
                System.out.println("Tu saldo actual es: " + saldo + "€");
                
            } else if (opc == 4) {
                System.out.println("Adiós, gracias por usar tu banco.");
                break;
                
            } else {
                System.out.println("Error: Opción no válida");
            }
        }
    }
}
