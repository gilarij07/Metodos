/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author dayan_000
 */

public class Metodos2 {
    public static void main(String[] args) {
        mostrarPares();
    }

    public static void mostrarPares() {
        int i;
        
        System.out.println("NÚMEROS PARES DEL 2 AL 100");
        for (i = 2; i <= 100; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
