package GETTERS_AND_SETTERS;

public class Termometro {

	private double celsius;

    // Aquí no necesitamos constructor con parámetros, usamos el set directamente
    public void setCelsius(double gradosC) {
        if (gradosC >= -273.15) {
            celsius = gradosC;
        } else {
        	System.out.println("Error: Temperatura menor al cero absoluto. Se asignará -273.15");
            celsius = -273.15;
        }
    }

    public double getFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }
}