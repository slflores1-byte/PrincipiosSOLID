/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package s.interfaces;

/**
 *
 * @author User
 */
public class SInterfaces {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Estudiante e = new Estudiante();
        Docente d = new Docente();
        Administrador a = new Administrador();
        e.estudiar();
        d.calificar();
        a.administrar();
    }
    
}
