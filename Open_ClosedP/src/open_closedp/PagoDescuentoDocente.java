/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package open_closedp;

/**
 *
 * @author User
 */
public class PagoDescuentoDocente implements Descuento{
    
    @Override
    public double calcularDescuento(Factura factura) { 
        return factura.getPago()-factura.getPago()*0.15;
    }
    
}
