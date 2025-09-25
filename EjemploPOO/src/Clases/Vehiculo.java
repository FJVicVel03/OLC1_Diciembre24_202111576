/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author SuperUser
 */
public class Vehiculo {
    
    private String marca;
    private String modelo;
    private int anio;
    private int velocidad;
    
    public Vehiculo(String marca, String modelo, int anio, int velocidad)
    {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.velocidad = velocidad;
        System.out.println("El vehículo fue creado: " + marca + "" + modelo + "" + anio + "" + velocidad);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if(marca!="")
        {
           this.marca = marca; 
        }else
        {
            System.out.println("La marca no puede estar vacía.");
        }
        
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if(modelo!="")
        {
            this.modelo = modelo;
        }else
        {
            System.out.println("El modelo no debe estar vacío.");
        }
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if(anio > 0)
        {
            this.anio = anio;
        }else
        {
            System.out.println("El año no puede ser negativo.");
        }
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        if(velocidad > 0)
        {
            this.velocidad = velocidad;
        }else
        {
            System.out.println("El vehiculo no puede tener velocidad negativa.");
        }
    }
    
    
    public void mostrarInformacion()
    {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año" + anio);
        System.out.println("Velocidad máxima: " + velocidad + "km/h");
    }
    
}

