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
public class AreaRectangulo extends Figura implements CalcularArea, MostrarResultado{
    protected double ancho;
    protected double alto;
    Scanner sc = new Scanner(System.in);
    public AreaRectangulo() {
    }

    public AreaRectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho*alto;
    }
    
    @Override
    public void ingresar() {
        System.out.println("---- INGRESO DE DATOS -----");
        System.out.print("Ingrese el ancho: ");
        ancho = sc.nextDouble();
        sc.nextLine();
        System.out.print("Ingrese el alto: ");
        alto = sc.nextDouble();
        sc.nextLine();
    }
    @Override
    public void mostrar() {
        System.out.println("El Area del Rectangulo es: " + calcularArea());
    }
}
