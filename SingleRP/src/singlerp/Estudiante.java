/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singlerp;

import java.util.Scanner;

public class Estudiante {
    private String nombres;
    private String apellidos;
    private String carrera;
    private double nota1;
    private double nota2;
    Scanner sc = new Scanner(System.in);
    public Estudiante() {
    }
    
    public Estudiante(String nombres, String apellidos, String carrera, double nota1, double nota2) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.carrera = carrera;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }
    
    public void ingresarDatos(){
        System.out.println("---INGRESO DE DATOS---");
        System.out.println("Ingrese los nombres del Estudiante: ");
        nombres = sc.nextLine();
        System.out.println("Ingrese los apellidos del Estudiante: ");
        apellidos = sc.nextLine();
        System.out.println("Ingrese la carrera del Estudiante: ");
        carrera = sc.nextLine();
        System.out.println("Ingrese la nota del parcial N°1: ");
        nota1 = sc.nextDouble();  
        sc.nextLine();
        System.out.println("Ingrese la nota del parcial N°2");
        nota2 = sc.nextDouble();
        sc.nextLine();
    }
    
}
