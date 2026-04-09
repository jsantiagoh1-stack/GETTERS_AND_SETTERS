package GETTERS_AND_SETTERS;

public class Reloj {

	private int hora;
    private int minuto;
    private int segundo;

    public Reloj(int h, int m, int s) {
        setHora(h);
        setMinuto(m);
        setSegundo(s);
    }

    public void setHora(int h) {
        if (h >= 0 && h <= 23) hora = h;
        else hora = 0;
    }

    public void setMinuto(int m) {
        if (m >= 0 && m <= 59) minuto = m;
        else minuto = 0;
    }

    public void setSegundo(int s) {
        if (s >= 0 && s <= 59) segundo = s;
        else segundo = 0;
    }

    public String mostrarHora() {
        return hora + ":" + minuto + ":" + segundo;
    }
}
