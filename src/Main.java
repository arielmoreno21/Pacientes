import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CentroMedico centro = new CentroMedico();

        int opcion;

        do {

            System.out.println("\n==============");
            System.out.println(" CENTRO MÉDICO");
            System.out.println("==============");
            System.out.println("1.- Registrar paciente");
            System.out.println("2.- Mostrar lista de espera");
            System.out.println("3.- Llamar siguiente paciente");
            System.out.println("4.- Mostrar cantidad de pacientes");
            System.out.println("5.- Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffe

            switch (opcion) {

                case 1:

                    System.out.print("\nIngrese el nombre del paciente: ");
                    String nombre = sc.nextLine();

                    centro.registrarPaciente(nombre);

                    break;

                case 2:

                    centro.mostrarCola();

                    break;

                case 3:

                    Paciente paciente = centro.atenderPaciente();

                    if (paciente != null) {

                        System.out.println("\nPaciente llamado al mostrador");
                        System.out.println("Nombre: " + paciente.getNombre());
                        System.out.println("Turno: " + paciente.getTurno());

                        System.out.println("\n===== LLENAR FICHA =====");

                        System.out.print("Cédula: ");
                        String cedula = sc.nextLine();

                        System.out.print("Edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Dirección: ");
                        String direccion = sc.nextLine();

                        System.out.print("Teléfono: ");
                        String telefono = sc.nextLine();

                        Ficha ficha = new Ficha(cedula, edad, direccion, telefono);

                        System.out.println("\n===== FICHA REGISTRADA =====");
                        System.out.println("Nombre: " + paciente.getNombre());
                        System.out.println("Turno: " + paciente.getTurno());
                        System.out.println(ficha);
                    }

                    break;

                case 4:

                    System.out.println("\nPacientes en espera: " + centro.cantidadPacientes());

                    break;

                case 5:

                    System.out.println("\nGracias por utilizar el sistema.");

                    break;

                default:

                    System.out.println("\nOpción inválida.");

            }

        } while (opcion != 5);

        sc.close();
    }
}

