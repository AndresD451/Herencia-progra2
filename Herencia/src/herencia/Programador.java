/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;

/**
 *
 * @author user
 */
public class Programador extends Trabajador_TechCorp {
    
    public String lenguajePrincipal;
    public String nivel;
    public String IDE;
    public int participacion_Proyectos;
    
    
    
    public Programador (String nombre, int edad, String identidad, String direccion, String num_Referencia, Double salario, String id_Trabajador, String tipoContrato, String area, String lenguajePrincipal, String nivel, String IDE, int participacion_Proyectos){
        
        super(nombre,edad,identidad,direccion,num_Referencia,salario,id_Trabajador,tipoContrato,area);
        this.lenguajePrincipal = lenguajePrincipal;
        this.nivel = nivel;
        this.IDE = IDE;
        this.participacion_Proyectos = participacion_Proyectos;
    }
    
    
    
    
    @Override
    public double calcularPago(){
        double bono = this.salario * 0.10;
        return this.salario + bono;
    }
    
    @Override
    public String accion(){
        return "Programando";
    }
    
    
}
