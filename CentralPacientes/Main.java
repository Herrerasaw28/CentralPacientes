package CentralPacientes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaPacientes lista = new ListaPacientes();
        int opcion;

        do {
            System.out.println("\n--- CENTRAL DE PACIENTES ---");
            System.out.println("1. Agregar paciente");
            System.out.println("2. Buscar paciente");
            System.out.println("3. Eliminar paciente");
            System.out.println("4. Mostrar todos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print("Edad: ");
                    int edad = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Clínica: ");
                    String clinica = sc.nextLine();

                    lista.agregar(new Paciente(id, nombre, edad, clinica));
                    System.out.println("Paciente agregado.");
                    break;

                case 2:
                    System.out.print("ID a buscar: ");
                    int idBuscar = sc.nextInt();
                    Paciente p = lista.buscar(idBuscar);

                    if (p != null) {
                        p.mostrar();
                    } else {
                        System.out.println("Paciente no encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("ID a eliminar: ");
                    int idEliminar = sc.nextInt();

                    if (lista.eliminar(idEliminar)) {
                        System.out.println("Paciente eliminado.");
                    } else {
                        System.out.println("No encontrado.");
                    }
                    break;

                case 4:
                    lista.mostrarTodos();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}
