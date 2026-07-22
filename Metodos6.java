/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 *
 * @author dayan_000
 */
public class Metodos6 {
    public static void main(String[] args) {
        int numeroAleatorio;
        numeroAleatorio = obtenerNumero();
        System.out.println("Número aleatorio obtenido (1 - 100): " + numeroAleatorio);
    }
    public static int obtenerNumero() {
        int aleatorio;
        aleatorio = (int) (Math.random() * 100) + 1;
        return aleatorio;
    }
}
