package GETTERS_AND_SETTERS;

public class Producto {

	private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String cod, String nom, double prec, int stk) {
        codigo = cod;
        nombre = nom;
        setPrecio(prec);
        setStock(stk);
    }

    // Setters con validaciones
    public void setPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) precio = nuevoPrecio;
        else { System.out.println("Error: Precio inválido."); precio = 1.0; }
    }

    public void setStock(int nuevoStock) {
        if (nuevoStock >= 0) stock = nuevoStock;
        else { System.out.println("Error: Stock negativo."); stock = 0; }
    }

    // Método de negocio
    public void vender(int cantidad) {
        if (cantidad <= stock && cantidad > 0) {
            stock = stock - cantidad;
            System.out.println("Venta exitosa. Stock restante: " + stock);
        } else {
            System.out.println("Error: No hay suficiente stock.");
        }
    }
}