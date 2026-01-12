/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package open_closedp;

/**
 *
 * @author User
 */
public interface CalcularDescuento {    
    public static Descuento calcular(int tipoCliente){
        switch(tipoCliente){
            case 1:
                return new PagoDescuentoEstudiante();
            case 2:
                return new PagoDescuentoDocente();
            case 3:
                return new PagoDescuentoAdmi();
            default:
                throw new IllegalArgumentException("Tipo de cliente no valido");
        }
    }
}
