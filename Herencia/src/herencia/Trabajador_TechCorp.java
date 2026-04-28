/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;

import java.time.LocalDate;

/**
 *
 * @author user
 */
public class Trabajador_TechCorp extends informacion_basica {
    
    public LocalDate fechaContratacion;
    public double salario;
    public String id_Trabajador;
    public String tipoContrato;
    public String area;
    
    //Se necesita calendar para esta clase por la fecha de contratacion, este inhiere las caracteristicas de la clase super
    public Trabajador_TechCorp (String nombre, int edad, String identidad, String direccion, String num_Referencia, Double salario, String id_Trabajador, String tipoContrato, String area){
       
        super(nombre,edad,identidad,direccion,num_Referencia);
        
        this.fechaContratacion = LocalDate.now();
        this.salario = salario;
        this.id_Trabajador = id_Trabajador;
        this.tipoContrato = tipoContrato;
        this.area = area;
        
    }
    
    
    public double calcularPago(){
        return this.salario;
    }
    
    
   public String accion(){
       return "Papeleo";
   }

    public LocalDate getFechaContratacion() {
        return fechaContratacion;
    }

    public double getSalario() {
        return salario;
    }

    public String getId_Trabajador() {
        return id_Trabajador;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public String getArea() {
        return area;
    }
   
   
    
    
}
