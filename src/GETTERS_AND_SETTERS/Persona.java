package GETTERS_AND_SETTERS;

public class Persona {

    private String nombre;
    private String apellido;
    private int edad;

    public Persona(String nom, String ape, int ed) {
        setNombre(nom);
        setApellido(ape);
        setEdad(ed); 
    }

    // Métodos GET (Para leer)
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getEdad() { return edad; }

    //  Métodos SET (Para modificar de forma segura)
    public void setNombre(String nuevoNombre) { nombre = nuevoNombre; }
    public void setApellido(String nuevoApellido) { apellido = nuevoApellido; }

    public void setEdad(int nuevaEdad) {
        if (nuevaEdad >= 0) {
            edad = nuevaEdad;
        } else {
            System.out.println("ERORR: LA EDAD NO PUEDE SER NEGATIVA. SE ASIGNARA 0.");
            edad = 0;
        }
    }
}
