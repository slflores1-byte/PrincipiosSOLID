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
public class AreaTriangulo extends Figura implements CalcularArea, MostrarResultado{
    private double base;
    private double altura;
    Scanner sc = new Scanner(System.in);
    public AreaTriangulo() {
    }

    public AreaTriangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
    
    @Override
    public void ingresar() {
        System.out.println("---- INGRESO DE DATOS -----");
        System.out.print("Ingrese la base: ");
        base = sc.nextDouble();
        sc.nextLine();
        System.out.print("Ingrese la altura: ");
        altura = sc.nextDouble();
        sc.nextLine();
    }
    
    @Override
    public void mostrar() {
        System.out.println("El Area del Triangulo es: " + calcularArea());
    }
}
