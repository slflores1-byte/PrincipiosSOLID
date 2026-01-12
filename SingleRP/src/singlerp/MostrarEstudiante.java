/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singlerp;

/**
 *
 * @author User
 */
public class MostrarEstudiante {
    public void mostrar(Estudiante e){
        CalcularPromedio promedio = new CalcularPromedio();
        System.out.println("---DATOS DEL ESTUDIANTE---");
        System.out.println("Apellidos y nombres: "+e.getApellidos()+" "+e.getNombres());
        System.out.println("Carrera: "+e.getCarrera());
        System.out.println("Promedio: "+promedio.calcularProm(e));
    }
}
