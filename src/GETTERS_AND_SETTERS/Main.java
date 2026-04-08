package GETTERS_AND_SETTERS;

public class Main {

public static void main(String[] args) {
        
        System.out.println("--- PRUEBA DE ENCAPSULAMIENTO ---");
        
     // --- 1. PRUEBA PERSONA ---
        System.out.println("========== 1. PERSONA ==========");
        Persona p1 = new Persona("Ana", "García", 25);
        System.out.println("Nombre: " + p1.getNombre() + " | Edad: " + p1.getEdad());
        System.out.println("Intentando poner edad negativa...");
        p1.setEdad(-10); // Debe bloquearlo y poner 0
        
        
     // --- 2. PRUEBA PRODUCTO ---
        System.out.println("\n========== 2. PRODUCTO ==========");
        Producto prod = new Producto("A01", "Mouse", -10.0, 5); // Precio inválido
        prod.vender(10); // Falla porque solo hay 5
        prod.vender(3);  // Venta exitosa
        
        
        
    }
}

