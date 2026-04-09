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
        
        
     // --- 3. PRUEBA CUENTA BANCARIA ---
        System.out.println("\n========== 3. CUENTA BANCARIA ==========");
        CuentaBancaria cuenta = new CuentaBancaria("Walter", 500.0, 1234);
        cuenta.retirar(100.0, 9999); // Falla por PIN
        cuenta.retirar(1000.0, 1234); // Falla por saldo
        cuenta.retirar(150.0, 1234); // Retiro exitoso
        
     // --- 4. PRUEBA CURSO ---
        System.out.println("\n========== 4. CURSO ==========");
        Curso curso = new Curso("Java", 80, 150, 70); // 150 es nota inválida
        System.out.println("Promedio final: " + curso.promedio() + " - " + curso.estado());
        
     // --- 5. PRUEBA ESTUDIANTE ---
        System.out.println("\n========== 5. ESTUDIANTE ==========");
        Estudiante est = new Estudiante("A01", "Luis", 90);
        System.out.println("El estudiante " + est.esBecado() + " tiene beca (true/false): " + est.esBecado());
        
     // --- 6. PRUEBA TERMÓMETRO ---
        System.out.println("\n========== 6. TERMÓMETRO ==========");
        Termometro termo = new Termometro();
        termo.setCelsius(-300); // Temperatura inválida
        termo.setCelsius(25);   // Temperatura válida
        System.out.println("25 °C equivalen a " + termo.getFahrenheit() + " °F");
        
     // --- 7. PRUEBA RELOJ ---
        System.out.println("\n========== 7. RELOJ ==========");
        Reloj relojMalo = new Reloj(25, 70, -5); // Todo inválido
        System.out.println("Hora validada (malos datos): " + relojMalo.mostrarHora());
        Reloj relojBueno = new Reloj(14, 30, 15);
        System.out.println("Hora validada (buenos datos): " + relojBueno.mostrarHora());
        
     // --- 8. PRUEBA CONTACTO ---
        System.out.println("\n========== 8. CONTACTO ==========");
        Contacto contacto = new Contacto("Pedro", "123", "pedro.com"); // Datos malos
        contacto.mostrarContacto();
        
        // --- 9. PRUEBA JUGADOR ---
        System.out.println("\n========== 9. JUGADOR ==========");
        Jugador jug = new Jugador("GamerPro");
        jug.actualizarPuntaje(500); // Fija récord
        jug.actualizarPuntaje(400); // No lo supera
        jug.actualizarPuntaje(800); // Nuevo récord
        
        // --- 10. PRUEBA FACTURA ---
        System.out.println("\n========== 10. FACTURA ==========");
        Factura fac = new Factura("F-001", "Monitor 4K", 2, 1500.0);
        fac.mostrarFactura();
        
    }
}

