/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package singlerp;

/**
 *
 * @author User
 */
public class SingleRP {

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();
        GuardarEstudiante guardar = new GuardarEstudiante();
        MostrarEstudiante mostrar = new MostrarEstudiante();
        estudiante.ingresarDatos();
        guardar.guardar();
        mostrar.mostrar(estudiante);
    }
    
}
