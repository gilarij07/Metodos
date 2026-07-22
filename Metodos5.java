/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author dayan_000
 */

import java.util.Scanner;

public class Metodos5 {
    public static void main(String[] args) {
        double num1;
        double num2;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        num1 = sc.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        num2 = sc.nextDouble();
        operaciones(num1, num2);
    }
    public static void operaciones(double a, double b) {
        double suma;
        double resta;
        double multiplicacion;
        double division;

        suma = a + b;
        resta = a - b;
        multiplicacion = a * b;
        
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);

        if (b != 0) {
            division = a / b;
            System.out.println("División: " + division);
        } else {
            System.out.println("División: No es posible dividir para cero.");
        }
    }
}