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

public class Metodos11 {
    public static void main(String[] args) {
        int numero;
        boolean esNumeroPar;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        numero = sc.nextInt();
        esNumeroPar = esPar(numero);

        System.out.println();
        if (esNumeroPar) {
            System.out.println("El número " + numero + " es PAR.");
        } else {
            System.out.println("El número " + numero + " es IMPAR.");
        }
    }
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }
}
