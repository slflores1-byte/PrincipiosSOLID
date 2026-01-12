/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package liskov;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Liskov {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Figura figura =null;
        int op;
        System.out.println("-----MENU-----");
        System.out.println("1. Cuadrado");
        System.out.println("2. Rectangulo");
        System.out.println("3. Triangulo");
        System.out.print("Ingrese una opcion: ");
        op = sc.nextInt();
        sc.nextLine();
        switch(op){
            case 1:
                figura = new AreaCuadrado();
                break;
            case 2:
                figura = new AreaRectangulo();
                break;
            case 3:
                figura = new AreaTriangulo();
                break;
            default:
                System.out.println("Opcion  no valida");
                break;
        }
        figura.ingresar();
        
        if(figura instanceof CalcularArea ca){
           ca.calcularArea();
        }
        
        if(figura instanceof MostrarResultado mr){
           mr.mostrar();
        }
    }
    
}
