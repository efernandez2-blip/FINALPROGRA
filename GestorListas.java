package proyecto3;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Administra:
 *  - Un mapa de listas separadas por clave "CodigoCurso-Seccion"
 *  - Una lista global ordenada descendentemente por nota (para opcion 5/6)
 */
public class GestorListas {

    // Listas agrupadas por curso-seccion
    private Map<String, ListaEnlazada> listasGrupales;

    // Lista global con TODOS los alumnos, ordenada desc por nota
    private ListaEnlazada listaGlobal;

    public GestorListas() {
        listasGrupales = new LinkedHashMap<>();
        listaGlobal    = new ListaEnlazada();
    }

    /** Inserta un alumno en su lista grupal y en la lista global */
    public void insertar(Alumno alumno) {
        String clave = alumno.getClave();
        listasGrupales.computeIfAbsent(clave, k -> new ListaEnlazada()).insertar(alumno);
        listaGlobal.insertar(alumno);
    }

    public Map<String, ListaEnlazada> getListasGrupales() {
        return listasGrupales;
    }

    public ListaEnlazada getListaGlobal() {
        return listaGlobal;
    }

    public boolean estaVacio() {
        return listaGlobal.estaVacia();
    }

    public int getTotalAlumnos() {
        return listaGlobal.getTamanio();
    }
}
