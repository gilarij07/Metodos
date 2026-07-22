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

public class Metodos9 {
    public static void main(String[] args) {
        double n1;
        double n2;
        double n3;
        double promedio;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la primera nota: ");
        n1 = sc.nextDouble();
        System.out.print("Ingrese la segunda nota: ");
        n2 = sc.nextDouble();
        System.out.print("Ingrese la tercera nota: ");
        n3 = sc.nextDouble();
        promedio = calcularPromedio(n1, n2, n3);
        System.out.println("Promedio obtenido: " + promedio);

        if (promedio >= 7.0) {
            System.out.println("Estado: APROBADO");
        } else {
            System.out.println("Estado: REPROBADO");
        }
    }
    public static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3.0;
    }
}
