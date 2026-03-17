package CentralPacientes;

public class ListaPacientes {
    Nodo cabeza;

    public ListaPacientes() {
        cabeza = null;
    }

    // Agregar paciente
    public void agregar(Paciente p) {
        Nodo nuevo = new Nodo(p);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
    }

    // Buscar por ID
    public Paciente buscar(int id) {
        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.paciente.id == id) {
                return actual.paciente;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // Eliminar paciente
    public boolean eliminar(int id) {
        if (cabeza == null) return false;

        if (cabeza.paciente.id == id) {
            cabeza = cabeza.siguiente;
            return true;
        }

        Nodo actual = cabeza;

        while (actual.siguiente != null) {
            if (actual.siguiente.paciente.id == id) {
                actual.siguiente = actual.siguiente.siguiente;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // Mostrar todos
    public void mostrarTodos() {
        Nodo actual = cabeza;

        if (actual == null) {
            System.out.println("Lista vacía");
            return;
        }

        while (actual != null) {
            actual.paciente.mostrar();
            actual = actual.siguiente;
        }
    }
}
