public class Ficha {

    private String cedula;
    private int edad;
    private String direccion;
    private String telefono;

    public Ficha(String cedula, int edad, String direccion, String telefono) {
        this.cedula = cedula;
        this.edad = edad;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getCedula() {
        return cedula;
    }

    public int getEdad() {
        return edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return "Cédula: " + cedula +
                "\nEdad: " + edad +
                "\nDirección: " + direccion +
                "\nTeléfono: " + telefono;
    }
}