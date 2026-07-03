import java.util.LinkedList;
import java.util.Queue;

public class CentroMedico {

    private Queue<Paciente> cola;
    private int siguienteTurno;

    public CentroMedico() {
        cola = new LinkedList<>();
        siguienteTurno = 1;
    }

    public void registrarPaciente(String nombre) {
        Paciente paciente = new Paciente(nombre, siguienteTurno);
        cola.offer(paciente);

        System.out.println("\nPaciente registrado correctamente.");
        System.out.println("Turno asignado: " + siguienteTurno);

        siguienteTurno++;
    }

    public void mostrarCola() {

        if (cola.isEmpty()) {
            System.out.println("\nNo existen pacientes en espera");
            return;
        }

        System.out.println("\n------- LISTA DE ESPERA -------");

        for (Paciente p : cola) {
            System.out.println(p);
        }
    }

    public Paciente atenderPaciente() {
        return cola.poll();
    }

    public int cantidadPacientes() {
        return cola.size();
    }
}

