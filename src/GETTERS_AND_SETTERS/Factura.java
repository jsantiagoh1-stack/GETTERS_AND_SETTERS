 package GETTERS_AND_SETTERS;

public class Factura {

	private String codigoFactura;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    public Factura(String cod, String desc, int cant, double prec) {
        codigoFactura = cod;
        descripcion = desc;
        setCantidad(cant);
        setPrecioUnitario(prec);
    }

    public void setCantidad(int cant) {
        if (cant > 0) cantidad = cant;
        else { System.out.println("Error: Cantidad inválida."); cantidad = 1; }
    }

    public void setPrecioUnitario(double prec) {
        if (prec > 0) precioUnitario = prec;
        else { System.out.println("Error: Precio unitario inválido."); precioUnitario = 1.0; }
    }

    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    public void mostrarFactura() {
        System.out.println("Factura: " + codigoFactura + " - " + descripcion);
        System.out.println("Cantidad: " + cantidad + " | Precio U: $" + precioUnitario);
        System.out.println("TOTAL A PAGAR: $" + calcularTotal());
    }
}