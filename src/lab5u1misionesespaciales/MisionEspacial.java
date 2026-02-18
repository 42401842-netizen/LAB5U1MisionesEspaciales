/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5u1misionesespaciales;

/**
 * Clase abstracta
 * @author xavis
 */
public abstract class MisionEspacial {
    // Declaración de campos comunes
    private String nombre;
    private String destino;
    private double duracionDias; //Deberia de ser int pero por la cantidad de números que va a devolver 
    //Son demasiado grandes y evitar errores en los cálculos
    private double distanciaKm;

    // Constructor actualizado con parámetros double 
    public MisionEspacial(String nombre, String destino, double duracionDias, double distanciaKm) {
        this.nombre = nombre;
        this.destino = destino;
        this.duracionDias = duracionDias;
        this.distanciaKm = distanciaKm;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(double duracionDias) {
        this.duracionDias = duracionDias;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }
    
    // Método abstracto para el cálculo de costos (devuelve double) 
    public abstract double calcularCostoOperacion();
    
    // Método abstracto para imprimir información en consola 
    public abstract void mostrarDetalles();
    
    // Implementación estándar para iniciar la misión 
    public void iniciarMision(){
        System.out.println("La mision: " + nombre + " con destino a " + destino + " ha sido iniciada.");
    }
    
    // Implementación estándar para finalizar la misión 
    public void finalizarMision(){
        System.out.println("La mision: " + nombre + " ha sido finalizada.\n");
    }
}