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

public class Metodos3 {
    public static void main(String[] args) {
        String nombre;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        nombre = sc.nextLine();
        saludar(nombre);
    }

    public static void saludar(String nombre) {
        System.out.println("Bienvenido " + nombre + ".");
    }
}