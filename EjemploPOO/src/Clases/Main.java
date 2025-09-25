/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author SuperUser
 */
public class Main {
    public static void main(String[] args) {
        //public Vehiculo(String marca, String modelo, int anio, int velocidad)
        Vehiculo v1 = new Vehiculo("Suzuki", "Jimny", 2025, 120);
        v1.mostrarInformacion();
        
        v1.setMarca("Toyota");
        v1.setModelo("Hilux");
        v1.setAnio(2020);
        v1.setVelocidad(150);
        v1.mostrarInformacion();
        
        v1.setMarca("");
        v1.setModelo("");
        v1.setAnio(-2020);
        v1.setVelocidad(-6);
        v1.mostrarInformacion();
        
        
    }
    
}
