package dominio;

public class Persona {

    // Encapsulamiento
    private String nombre;

    // Constructor
    public Persona(String nombre) {

        setNombre(nombre);
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    // Setter con validación
    public void setNombre(String nombre) {

        if (nombre != null && !nombre.trim().isEmpty()) {

            this.nombre = nombre;

        } else {

            this.nombre = "Sin nombre";
        }
    }
}