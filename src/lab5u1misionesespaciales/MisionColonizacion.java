/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5u1misionesespaciales;

/**
 * Definición de la subclase MisionColonizacion que hereda de la clase abstracta MisionEspacial
 * @author xavis
 */
public class MisionColonizacion extends MisionEspacial implements Autoreparable{
   // Atributo específico  
    private int numColonos;

    // Constructor que recibe los datos básicos y los específicos de colonización
    public MisionColonizacion(String nombre, String destino, double duracionDias, double distanciaKm, int numColonos) {
        // Llama al constructor de la superclase MisionEspacial 
        super(nombre, destino, duracionDias, distanciaKm);
        
        // Validación para asegurar que la misión tenga personal
        if(numColonos < 1){
            throw new IllegalArgumentException("No puede haber menos de 1 colono");
        } else {
            this.numColonos = numColonos;
        }
    }
    
    // Implementación obligatoria para calcular el costo total 
    @Override
    public double calcularCostoOperacion() {
        // Se usa .0 para forzar que el cálculo sea double y evitar números negativos por desbordamiento
        // Costo: $100k por km + $500k por día + $100k por colono (incluye módulos habitacionales) 
        return (100000.0 * getDistanciaKm()) + (500000.0 * getDuracionDias()) + (100000.0 * numColonos);
    }

    // Método para imprimir los datos de la misión en pantalla 
    @Override
    public void mostrarDetalles() {
        System.out.println("Nombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Numero de colonos: " + numColonos);
        // Muestra el estado de la interfaz Autoreparable implementada 
        System.out.println("Reparacion: " + ejecutarAutoreparacion());
    }
    
    // Implementación del método de la interfaz Autoreparable 
    @Override
    public String ejecutarAutoreparacion() {
        // Devuelve el mensaje específico 
        return "Efectua autoreparacion";
    }
}
