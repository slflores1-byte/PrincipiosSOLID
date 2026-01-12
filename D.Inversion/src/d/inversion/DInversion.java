/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package d.inversion;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class DInversion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Notificacion notificacion=null;
        String mensaje;
        int op;
        System.out.println("Ingrese el mensaje: ");
        mensaje = sc.nextLine();
        System.out.println("     ");
        System.out.println("---- MENU ----");
        System.out.println("1. Correo electronico.");
        System.out.println("2. Mensajes SMS.");
        System.out.println("3. Mensaje WhatsApp");
        System.out.print("Ingrese una opcion: ");
        op = sc.nextInt();
        System.out.println("        ");
        switch(op){
            case 1:
                notificacion = new CorreoNotificacion();
                break;
            case 2: 
                notificacion = new SmsNotificacion();
                break;
            case 3:
                notificacion=new WhatsAppNotificacion();
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }
        ServicioNotificacion servicio = new ServicioNotificacion(notificacion);
        servicio.notificar(mensaje);
    }
    
}
