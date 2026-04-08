package GETTERS_AND_SETTERS;

public class Main {

public static void main(String[] args) {
        
        System.out.println("--- PRUEBA DE ENCAPSULAMIENTO ---");
        
        // Creamos la persona enviando los datos
        Persona p1 = new Persona("Ana", "García", 25);
        
        // Usamos los GET para leer los datos que están privados
        System.out.println("Nombre: " + p1.getNombre());
        System.out.println("Edad: " + p1.getEdad());

        System.out.println("\n--- PROBANDO LA VALIDACIÓN ---");
        
        // Intentamos ponerle una edad negativa usando el SET
        p1.setEdad(-10); 
        
        System.out.println("Edad después del intento: " + p1.getEdad());
    }
}