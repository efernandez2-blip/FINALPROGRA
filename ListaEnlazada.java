package proyecto3;

/**
 * Lista enlazada simple que mantiene THREE versiones de orden
 * en TRES cadenas independientes de nodos:
 *   - cabezaNombre  : orden ascendente por nombre
 *   - cabezaCarnet  : orden ascendente por carnet
 *   - cabezaNota    : orden descendente por nota
 *
 * Cada Nodo guarda un puntero "siguiente" que se usa para UNA
 * de las cadenas; por ello duplicamos los nodos entre las listas
 * (los objetos Alumno NO se duplican, solo los Nodo-envoltura).
 */
public class ListaEnlazada {

    // Cabezas de las tres listas independientes
    private Nodo cabezaNombre;   // asc por nombre
    private Nodo cabezaCarnet;   // asc por carnet
    private Nodo cabezaNota;     // desc por nota

    private int tamanio;

    public ListaEnlazada() {
        cabezaNombre = null;
        cabezaCarnet = null;
        cabezaNota   = null;
        tamanio = 0;
    }

    public int getTamanio() { return tamanio; }
    public boolean estaVacia() { return tamanio == 0; }

    // ─────────────────────────────────────────────
    //  INSERCION (mantiene orden en las 3 listas)
    // ─────────────────────────────────────────────

    public void insertar(Alumno alumno) {
        insertarPorNombre(alumno);
        insertarPorCarnet(alumno);
        insertarPorNota(alumno);
        tamanio++;
    }

    /** Insercion ordenada ascendente por nombre */
    private void insertarPorNombre(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);
        if (cabezaNombre == null ||
                alumno.getNombre().compareToIgnoreCase(cabezaNombre.dato.getNombre()) <= 0) {
            nuevo.siguiente = cabezaNombre;
            cabezaNombre = nuevo;
            return;
        }
        Nodo actual = cabezaNombre;
        while (actual.siguiente != null &&
                alumno.getNombre().compareToIgnoreCase(actual.siguiente.dato.getNombre()) > 0) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    /** Insercion ordenada ascendente por carnet */
    private void insertarPorCarnet(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);
        if (cabezaCarnet == null ||
                alumno.getCarnet() <= cabezaCarnet.dato.getCarnet()) {
            nuevo.siguiente = cabezaCarnet;
            cabezaCarnet = nuevo;
            return;
        }
        Nodo actual = cabezaCarnet;
        while (actual.siguiente != null &&
                alumno.getCarnet() > actual.siguiente.dato.getCarnet()) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    /** Insercion ordenada descendente por nota */
    private void insertarPorNota(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);
        if (cabezaNota == null ||
                alumno.getNota() >= cabezaNota.dato.getNota()) {
            nuevo.siguiente = cabezaNota;
            cabezaNota = nuevo;
            return;
        }
        Nodo actual = cabezaNota;
        while (actual.siguiente != null &&
                alumno.getNota() < actual.siguiente.dato.getNota()) {
            actual = actual.siguiente;
        }
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
    }

    // ─────────────────────────────────────────────
    //  ACCESO A LAS CABEZAS (para recorrido externo)
    // ─────────────────────────────────────────────

    public Nodo getCabezaNombre() { return cabezaNombre; }
    public Nodo getCabezaCarnet() { return cabezaCarnet; }
    public Nodo getCabezaNota()   { return cabezaNota;   }

    // ─────────────────────────────────────────────
    //  UTILIDADES: nota max/min y promedio
    // ─────────────────────────────────────────────

    public double getNotaMaxima() {
        if (cabezaNota == null) return 0;
        return cabezaNota.dato.getNota(); // lista desc: primero = mayor
    }

    public double getNotaMinima() {
        if (cabezaNota == null) return 0;
        Nodo actual = cabezaNota;
        while (actual.siguiente != null) actual = actual.siguiente;
        return actual.dato.getNota();
    }

    public Alumno getAlumnoConNotaMaxima() {
        if (cabezaNota == null) return null;
        return cabezaNota.dato;
    }

    public Alumno getAlumnoConNotaMinima() {
        if (cabezaNota == null) return null;
        Nodo actual = cabezaNota;
        while (actual.siguiente != null) actual = actual.siguiente;
        return actual.dato;
    }

    public double getPromedio() {
        if (tamanio == 0) return 0;
        double suma = 0;
        Nodo actual = cabezaNota;
        while (actual != null) {
            suma += actual.dato.getNota();
            actual = actual.siguiente;
        }
        return suma / tamanio;
    }
}
