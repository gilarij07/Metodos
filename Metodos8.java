/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author dayan_000
 */

import java.util.Scanner;

public class Metodos8 {
    public static void main(String[] args) {
        double base;
        double altura;
        double areaCalculada;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la base del rectángulo: ");
        base = sc.nextDouble();

        System.out.print("Ingrese la altura del rectángulo: ");
        altura = sc.nextDouble();
        areaCalculada = calcularArea(base, altura);
        System.out.println("\nEl área del rectángulo es: " + areaCalculada);
    }
    public static double calcularArea(double base, double altura) {
        return base * altura;
    }
}
