/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5u1misionesespaciales;

/**
 *
 * @author xavis
 */
public class MisionExploracion extends MisionEspacial implements Comunicable, Autoreparable{
    // Atributo específico para el nivel de dificultad (1-3) 
    private int nvlDificultad;

    // Constructor actualizado con parámetros double para duración y distancia
    public MisionExploracion(String nombre, String destino, double duracionDias, double distanciaKm, int nvlDificultad) {
        super(nombre, destino, duracionDias, distanciaKm);
        // Validación del rango de dificultad permitido 
        if (nvlDificultad >= 1 && nvlDificultad <= 3) {
            this.nvlDificultad = nvlDificultad;
        } else {
            throw new IllegalArgumentException("El nivel de dificultad debe ser 1, 2 o 3");
        }
    }
    
    // Calcula el costo total basado en distancia, días y dificultad 
    @Override
    public double calcularCostoOperacion() {
        double costoPorNivel; // Se cambia a double para consistencia en el cálculo
        
        // Asignación de costo adicional según el nivel de dificultad
        switch(nvlDificultad) {
            case 1:
                costoPorNivel = 30000.0;
                break;
            case 2:
                costoPorNivel = 50000.0;
                break;
            default: // Nivel 3
                costoPorNivel = 80000.0;
                break; 
        }
        
        // Cálculo final usando .0 para evitar desbordamiento numérico (overflow) 
        return (100000.0 * getDistanciaKm()) + (500000.0 * getDuracionDias()) + costoPorNivel;
    }

    // Imprime la información completa de la misión en consola
    @Override
    public void mostrarDetalles() {
        System.out.println("Nombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Nivel de dificultad: " + nvlDificultad);
        // Llamada a los métodos de las interfaces implementadas 
        System.out.println("Transmision: " + transmitirDatos());
        System.out.println("Reparacion: " + ejecutarAutoreparacion());
    }

    // Implementación de la interfaz Comunicable 
    @Override
    public String transmitirDatos() {
        return "Transmite datos";
    }
    
    // Implementación de la interfaz Autoreparable 
    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua autoreparacion";
    }
}
