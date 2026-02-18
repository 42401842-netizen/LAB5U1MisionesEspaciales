/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab5u1misionesespaciales;

/**
 *
 * @author xavis
 */
public class MisionInvestigacion extends MisionEspacial implements Comunicable, Autoreparable{
    //Declaración de campos específicos
    private int numExperimentos;
    private int numCientificos;

    // Constructor que inicializa los atributos básicos y específicos 
    // Se ajustan duracionDias y distanciaKm a double para coincidir con la superclase
    public MisionInvestigacion(String nombre, String destino, double duracionDias, double distanciaKm, int numExperimentos, int numCientificos) {
        super(nombre, destino, duracionDias, distanciaKm);
        
        // Validaciones para asegurar datos lógicos en la misión
        if(numExperimentos < 1){
            throw new IllegalArgumentException("No puede haber menos de 1 experimento");
        } else {
            this.numExperimentos = numExperimentos;
        }
        
        if(numCientificos < 1){
            throw new IllegalArgumentException("No puede haber menos de 1 científico");
        } else {
            this.numCientificos = numCientificos;
        }
    }

    // Calcula el costo total sumando los costos base y los cargos por experimentos y científicos 
    @Override
    public double calcularCostoOperacion() {
        // Se utiliza .0 en las constantes para asegurar que el cálculo sea double y evitar overflow
        // $100k por km, $500k por día, $100k por experimento y $10k por científico 
        return (100000.0 * getDistanciaKm()) + 
               (500000.0 * getDuracionDias()) + 
               (100000.0 * numExperimentos) + 
               (10000.0 * numCientificos);
    }

    // Imprime en consola todos los detalles de la misión de investigación 
    @Override
    public void mostrarDetalles() {
        System.out.println("Nombre de la mision: " + getNombre());
        System.out.println("Duracion en dias: " + getDuracionDias());
        System.out.println("Distancia en KM: " + getDistanciaKm());
        System.out.println("Destino: " + getDestino());
        System.out.println("Numero de experimentos: " + numExperimentos);
        System.out.println("Numeros de cientificos: " + numCientificos);
        // Llamada a los métodos de las interfaces implementadas 
        System.out.println("Transmision: " + transmitirDatos());
        System.out.println("Reparacion: " + ejecutarAutoreparacion());
    }
    
    // Implementación de la interfaz Comunicable: devuelve el mensaje de transmisión 
    @Override
    public String transmitirDatos() {
        return "Transmite datos";
    }

    // Implementación de la interfaz Autoreparable: devuelve el mensaje de reparación 
    @Override
    public String ejecutarAutoreparacion() {
        return "Efectua autoreparacion";
    }
}
