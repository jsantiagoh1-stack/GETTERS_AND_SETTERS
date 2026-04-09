package GETTERS_AND_SETTERS;

public class Curso {

	private String nombreCurso;
    private double nota1;
    private double nota2;
    private double nota3;

    public Curso(String nom, double n1, double n2, double n3) {
        nombreCurso = nom;
        setNota1(n1); setNota2(n2); setNota3(n3);
    }

    public void setNota1(double n1) {
        if (n1 >= 0 && n1 <= 100) nota1 = n1; else nota1 = 0;
    }
    public void setNota2(double n2) {
        if (n2 >= 0 && n2 <= 100) nota2 = n2; else nota2 = 0;
    }
    public void setNota3(double n3) {
        if (n3 >= 0 && n3 <= 100) nota3 = n3; else nota3 = 0;
    }

    public double promedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public String estado() {
        if (promedio() >= 61) return "APROBADO";
        else return "REPROBADO";
    }
}
