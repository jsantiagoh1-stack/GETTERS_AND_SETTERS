package GETTERS_AND_SETTERS;

public class CuentaBancaria {

	private String titular;
    private double saldo;
    private int pin;

    public CuentaBancaria(String tit, double sal, int p) {
        titular = tit;
        saldo = sal;
        pin = p;
    }

    public void retirar(double monto, int pinIngresado) {
        if (pinIngresado == pin) {
            if (monto <= saldo && monto > 0) {
                saldo = saldo - monto;
                System.out.println("RETIRO EXITOSO. NUEVO SALDO: $" + saldo);
            } else {
                System.out.println("ERROR: SALDO INSUFICIENTE O MONTO INVALIDO.");
            }
        } else {
            System.out.println("ERROR: PIN INCORRECTO. OPERACION BLOQUEADA!.");
        }
    }
}
