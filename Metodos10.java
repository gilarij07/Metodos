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

public class Metodos10 {
    public static void main(String[] args) {
        int num1;
        int num2;
        int resultadoMayor;
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        num1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        num2 = sc.nextInt();
        resultadoMayor = mayor(num1, num2);
        System.out.println("El número mayor entre " + num1 + " y " + num2 + " es: " + resultadoMayor);
    }
    public static int mayor(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
}
