/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Modelo.DocenteAbs;

/**
 *
 * @author Dell
 */


// no se puede 
import Modelo.CalcularSueldo;
import Modelo.DocenteAbs;

/**
 *
 * @author User
 */
public class main {
    public static void main(String[] args) {  // NO SE PUEDEN INSTARURAR OBJETOS DE UNA INTERFAZ POR EL MOTIVO DEL CONTRATO SE DEBE INSTANCIAR DESDE LA CLASE CONTRATANTE
        /*CalcularSueldo p1= new CalcularSueldo() {
            @Override
            public double calcularSueldo() {
                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }
        };*/
       
        DocenteAbs p1 = new DocenteAbs();
        
        p1.setCedulaPersona("1005444698");
        p1.setCarreraenseña("tsdS");
        p1.setNumeroHijos(2);
        
        System.out.println(p1.calcularSueldo());
        
        
    }
    
    
}

