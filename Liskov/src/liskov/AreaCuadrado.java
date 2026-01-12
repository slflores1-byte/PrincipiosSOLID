/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package liskov;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class AreaCuadrado extends Figura implements CalcularArea, MostrarResultado {
    private double lado;
    Scanner sc = new Scanner(System.in);
    public AreaCuadrado() {
    }

    public AreaCuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado*lado;
    }

    @Override
    public void ingresar() {
        System.out.println("---- INGRESO DE DATOS -----");
        System.out.print("Ingrese el lado: ");
        lado = sc.nextDouble();
        sc.nextLine();
    }
    
    @Override
    public void mostrar() {
        System.out.println("El Area del Cuadrado es: " + calcularArea());
    }
    
}
