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
        Calculos calculos = new Calculos();

        // Jenkins can pass a sample operation as arguments so it appears in Console Output.
        if (args.length == 3) {
            try {
                double primero = Double.parseDouble(args[0]);
                String operacion = args[1];
                double segundo = Double.parseDouble(args[2]);
                double resultado = calcular(calculos, primero, operacion, segundo);
                System.out.println("Calculadora: " + primero + " " + operacion + " " + segundo + " = " + resultado);
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
            return;
        }

        Scanner entrada = new Scanner(System.in);

        System.out.println("Mini calculadora (+, -, *, /)");
        System.out.print("Primer número: ");
        double primero = entrada.nextDouble();
        System.out.print("Operación: ");
        String operacion = entrada.next();
        System.out.print("Segundo número: ");
        double segundo = entrada.nextDouble();

        try {
            double resultado = calcular(calculos, primero, operacion, segundo);
            System.out.println("Resultado: " + resultado);
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }

    private static double calcular(Calculos calculos, double primero, String operacion, double segundo) {
        switch (operacion) {
            case "+":
                return calculos.sumar(primero, segundo);
            case "-":
                return calculos.restar(primero, segundo);
            case "*":
                return calculos.multiplicar(primero, segundo);
            case "/":
                return calculos.dividir(primero, segundo);
            default:
                throw new IllegalArgumentException("Operación no válida.");
        }
    }
}
