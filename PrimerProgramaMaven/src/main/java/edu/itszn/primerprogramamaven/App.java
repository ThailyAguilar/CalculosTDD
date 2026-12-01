/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
//Hola soy Thai
package edu.itszn.primerprogramamaven;

import java.util.Scanner;

/**
 *
 * @author Darre
 */
public class App {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Calculos calculos = new Calculos();

        System.out.println("Mini calculadora (+, -, *, /)");
        System.out.print("Primer número: ");
        double primero = entrada.nextDouble();
        System.out.print("Operación: ");
        String operacion = entrada.next();
        System.out.print("Segundo número: ");
        double segundo = entrada.nextDouble();

        try {
            double resultado;
            switch (operacion) {
                case "+":
                    resultado = calculos.sumar(primero, segundo);
                    break;
                case "-":
                    resultado = calculos.restar(primero, segundo);
                    break;
                case "*":
                    resultado = calculos.multiplicar(primero, segundo);
                    break;
                case "/":
                    resultado = calculos.dividir(primero, segundo);
                    break;
                default:
                    System.out.println("Operación no válida.");
                    return;
            }
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
