package GETTERS_AND_SETTERS;

public class Contacto {

	private String nombre;
    private String telefono;
    private String email;

    public Contacto(String nom, String tel, String correo) {
        nombre = nom;
        setTelefono(tel);
        setEmail(correo);
    }

    public void setTelefono(String tel) {
        if (tel.length() == 8) {
            telefono = tel;
        } else {
            System.out.println("Error: El teléfono debe tener exactamente 8 dígitos.");
            telefono = "00000000";
        }
    }

    public void setEmail(String correo) {
        if (correo.contains("@")) {
            email = correo;
        } else {
            System.out.println("Error: El email debe contener un '@'.");
            email = "sin@correo.com";
        }
    }

    public void mostrarContacto() {
        System.out.println("Nombre: " + nombre + " | Tel: " + telefono + " | Email: " + email);
    }
}