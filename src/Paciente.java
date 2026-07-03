public class Paciente {
    private String nombre;
    private int turno;

    public Paciente(String nombre, int turno){
        this.nombre=nombre;
        this.turno=turno;
    }
    public String getNombre(){
        return nombre;
    }
    @Override
    public String toString(){
        return "Turno:"+ turno + "| Nombre:" + nombre;
    }
}


