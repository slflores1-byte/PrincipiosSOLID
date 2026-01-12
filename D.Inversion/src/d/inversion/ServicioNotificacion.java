/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package d.inversion;

/**
 *
 * @author User
 */
public class ServicioNotificacion {
    private Notificacion notis;

    public ServicioNotificacion() {
    }

    public ServicioNotificacion(Notificacion notis) {
        this.notis = notis;
    }
    
    public void notificar(String mensaje){
        notis.enviar(mensaje);
    }
}
