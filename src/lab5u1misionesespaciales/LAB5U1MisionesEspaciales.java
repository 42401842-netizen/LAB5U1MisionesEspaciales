/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab5u1misionesespaciales;

import java.util.ArrayList;

/**
 *
 * @author xavis
 */
public class LAB5U1MisionesEspaciales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crea una colección de tipo ArrayList para almacenar objetos que hereden de MisionEspacial 
        ArrayList <MisionEspacial> misiones = new ArrayList<>();

        // Instanciación de misiones específicas (Exploración, Colonización e Investigación) 
        // Se pasan los parámetros: nombre, destino, duración, distancia y los atributos únicos de cada clase 
        MisionExploracion mision1 = new MisionExploracion("TerraNova","Pandora", 120, 1500, 3);

        MisionColonizacion mision2 = new MisionColonizacion("MarsAlpha","Marte", 365, 225000000, 50);

        MisionInvestigacion mision3 = new MisionInvestigacion("DeepSpace","Europa", 90, 500000, 10, 5);

        // Agregando los objetos creados a la colección 
        misiones.add(mision1);
        misiones.add(mision2);
        misiones.add(mision3);

        // Recorrido de la colección utilizando un bucle for-each 
        for (MisionEspacial mision : misiones) {
            // Llama al método común para iniciar la misión 
            mision.iniciarMision();

            // Ejecuta el cálculo del costo según el tipo de misión (Polimorfismo/Enlace dinámico) 
            System.out.println("\nCosto total de la mision: " + mision.calcularCostoOperacion());

            // Imprime los detalles técnicos específicos de cada objeto 
            mision.mostrarDetalles();

            System.out.println();
            // Llama al método común para finalizar la misión 
            mision.finalizarMision();
        }
    }
}