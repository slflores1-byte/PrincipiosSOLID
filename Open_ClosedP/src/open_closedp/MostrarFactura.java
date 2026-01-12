/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package open_closedp;

/**
 *
 * @author User
 */
public class MostrarFactura {
    public void mostrar(Factura factura){
        Descuento descuento = CalcularDescuento.calcular(factura.getTipoCliente());
        System.out.println("---------------FACTURA---------------");
        System.out.println("Nombres y Apellidos: "+factura.getNombreCliente());
        System.out.println("Id: "+factura.getId());
        System.out.println("Tipo cliente: "+factura.getTipoCliente());
        System.out.println("Pago: "+factura.getPago());
        System.out.println("Pago final(con descuento): "+descuento.calcularDescuento(factura));
        System.out.println("-------------------------------------");
    }
}
