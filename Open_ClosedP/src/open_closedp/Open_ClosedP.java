/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package open_closedp;

/**
 *
 * @author User
 */
public class Open_ClosedP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("----IMPORTANTE----");
        System.out.println("Tipo de Clientes: ");
        System.out.println("1. Estudiante.");
        System.out.println("2. Docente.");
        System.out.println("3. Administrativo.");
        System.out.println("                 ");
        Factura factura = new Factura();
        MostrarFactura mostrar = new MostrarFactura();
        factura.ingresarFactura();
        mostrar.mostrar(factura);
    }
    
}
