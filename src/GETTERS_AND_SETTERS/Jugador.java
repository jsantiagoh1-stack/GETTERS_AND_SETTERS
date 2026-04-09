package GETTERS_AND_SETTERS;

public class Jugador {

	private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

    public Jugador(String nom) {
        nombre = nom;
        puntajeActual = 0;
        puntajeMaximo = 0;
    }

    public void actualizarPuntaje(int nuevoPuntaje) {
        if (nuevoPuntaje >= 0) {
            puntajeActual = nuevoPuntaje;
            System.out.println("\nPuntaje actualizado a: " + puntajeActual);
            
            if (nuevoPuntaje > puntajeMaximo) {
                puntajeMaximo = nuevoPuntaje;
                System.out.println("¡NUEVO RÉCORD de " + nombre + "! Máximo actual: " + puntajeMaximo);
            } else {
                System.out.println("No superaste tu récord de " + puntajeMaximo);
            }
        } else {
            System.out.println("Error: El puntaje no puede ser negativo.");
        }
    }
}
