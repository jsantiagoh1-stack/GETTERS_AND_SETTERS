package GETTERS_AND_SETTERS;

public class Estudiante {

	private String carnet;
    private String nombre;
    private double promedio;

    public Estudiante(String car, String nom, double prom) {
        carnet = car;
        nombre = nom;
        setPromedio(prom);
    }

    public void setPromedio(double prom) {
        if (prom >= 0 && prom <= 100) {
            promedio = prom;
        } else {
            System.out.println("ERROR: PROMEDIO FUERA DEL RANGO. SE SIGNARA 0.");
            promedio = 0;
        }
    }

    public boolean esBecado() {
        if (promedio >= 85) return true;
        else return false;
    }
}