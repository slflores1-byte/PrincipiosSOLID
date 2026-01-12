/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package open_closedp;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Factura {
    private String nombreCliente;
    private String id;
    private int tipoCliente;
    private double pago;
    Scanner sc = new Scanner(System.in);
    
    public Factura(String nombreCliente, String id, int tipoCliente, double pago) {
        this.nombreCliente = nombreCliente;
        this.id = id;
        this.tipoCliente = tipoCliente;
        this.pago = pago;
    }

    public Factura() {
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(int tipoCliente) {
        this.tipoCliente = tipoCliente;
    }    

    public double getPago() {
        return pago;
    }

    public void setPago(double pago) {
        this.pago = pago;
    }
    
    public void ingresarFactura(){
        System.out.println("----INGRESO DE DATOS----");
        System.out.println("Ingresar nombres y apellidos: ");
        nombreCliente = sc.nextLine();
        System.out.println("Ingresar id: ");
        id = sc.nextLine();
        System.out.println("Ingresar tipoCliente: ");
        tipoCliente = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el pago: ");
        pago = sc.nextDouble();
        sc.nextLine();
    }
}
