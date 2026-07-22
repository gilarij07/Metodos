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

public class Metodos4 {
    public static void main(String[] args) {
        String nombre;
        int edad;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre: ");
        nombre = sc.nextLine();

        System.out.print("Ingrese la edad: ");
        edad = sc.nextInt();
        mostrarDatos(nombre, edad);
    }
    public static void mostrarDatos(String nombre, int edad) {
        System.out.println("DATOS REGISTRADOS");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);

        if (edad >= 18) {
            System.out.println("Estado: Es mayor de edad.");
        } else {
            System.out.println("Estado: Es menor de edad.");
        }
    }
}
