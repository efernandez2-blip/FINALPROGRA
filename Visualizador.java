package proyecto3;

import java.util.Map;

public class Visualizador {

    public static void mostrarArchivoOriginal(java.util.List<String> lineas) {
        encabezado("CONTENIDO ORIGINAL DEL ARCHIVO");
        System.out.printf("  %-3s  %-12s  %-25s  %-6s  %-4s  %s%n",
                "No.", "Carnet", "Nombre", "Codigo", "Sec", "Nota");
        separador(75);
        int i = 1;
        for (String linea : lineas) {
            System.out.printf("  %-3d  %s%n", i++, linea);
        }
        separador(75);
        System.out.println("  Total de registros: " + lineas.size());
        System.out.println();
    }

    public static void mostrarPorNombre(Map<String, ListaEnlazada> listas) {
        encabezado("LISTADO ORDENADO ASCENDENTE POR NOMBRE (por seccion)");
        for (Map.Entry<String, ListaEnlazada> entry : listas.entrySet()) {
            String[] partes = entry.getKey().split("-", 2);
            String curso   = partes[0];
            String seccion = partes.length > 1 ? partes[1] : "?";

            subEncabezado("Curso: " + curso + "  |  Seccion: " + seccion);
            System.out.printf("  %-4s  %-25s  %-12s  %s%n", "No.", "Nombre", "Carnet", "Nota");
            separador(60);

            Nodo actual = entry.getValue().getCabezaNombre();
            int pos = 1;
            while (actual != null) {
                System.out.printf("  %-4d  %-25s  %-12d  %.2f%n",
                        pos++,
                        actual.dato.getNombre(),
                        actual.dato.getCarnet(),
                        actual.dato.getNota());
                actual = actual.siguiente;
            }
            System.out.println();
        }
    }

    public static void mostrarPorCarnet(Map<String, ListaEnlazada> listas) {
        encabezado("LISTADO ORDENADO ASCENDENTE POR CARNET (por seccion)");
        for (Map.Entry<String, ListaEnlazada> entry : listas.entrySet()) {
            String[] partes = entry.getKey().split("-", 2);
            String curso   = partes[0];
            String seccion = partes.length > 1 ? partes[1] : "?";

            subEncabezado("Curso: " + curso + "  |  Seccion: " + seccion);
            System.out.printf("  %-4s  %-12s  %-25s  %s%n", "No.", "Carnet", "Nombre", "Nota");
            separador(60);

            Nodo actual = entry.getValue().getCabezaCarnet();
            int pos = 1;
            while (actual != null) {
                System.out.printf("  %-4d  %-12d  %-25s  %.2f%n",
                        pos++,
                        actual.dato.getCarnet(),
                        actual.dato.getNombre(),
                        actual.dato.getNota());
                actual = actual.siguiente;
            }
            System.out.println();
        }
    }

    public static void mostrarPorNota(ListaEnlazada listaGlobal) {
        encabezado("LISTADO ORDENADO DESCENDENTE POR NOTA (global)");
        System.out.printf("  %-4s  %-7s  %-12s  %-25s  %-6s  %s%n",
                "No.", "Nota", "Carnet", "Nombre", "Codigo", "Sec");
        separador(70);

        Nodo actual = listaGlobal.getCabezaNota();
        int pos = 1;
        while (actual != null) {
            System.out.printf("  %-4d  %-7.2f  %-12d  %-25s  %-6s  %s%n",
                    pos++,
                    actual.dato.getNota(),
                    actual.dato.getCarnet(),
                    actual.dato.getNombre(),
                    actual.dato.getCodigoCurso(),
                    actual.dato.getSeccion());
            actual = actual.siguiente;
        }
        separador(70);
        System.out.printf("  Total: %d alumnos%n%n", listaGlobal.getTamanio());
    }

    public static void mostrarExtremosNotas(ListaEnlazada listaGlobal) {
        encabezado("5 NOTAS MAS ALTAS Y 5 NOTAS MAS BAJAS");

        subEncabezado("TOP 5 - NOTAS MAS ALTAS");
        System.out.printf("  %-4s  %-7s  %-12s  %-25s  %-6s  %s%n",
                "No.", "Nota", "Carnet", "Nombre", "Codigo", "Sec");
        separador(70);

        Nodo actual = listaGlobal.getCabezaNota();
        int conta = 0;
        while (actual != null && conta < 5) {
            conta++;
            System.out.printf("  %-4d  %-7.2f  %-12d  %-25s  %-6s  %s%n",
                    conta,
                    actual.dato.getNota(),
                    actual.dato.getCarnet(),
                    actual.dato.getNombre(),
                    actual.dato.getCodigoCurso(),
                    actual.dato.getSeccion());
            actual = actual.siguiente;
        }
        System.out.println();

        subEncabezado("BOTTOM 5 - NOTAS MAS BAJAS");
        System.out.printf("  %-4s  %-7s  %-12s  %-25s  %-6s  %s%n",
                "No.", "Nota", "Carnet", "Nombre", "Codigo", "Sec");
        separador(70);

        java.util.ArrayList<Alumno> todos = new java.util.ArrayList<>();
        actual = listaGlobal.getCabezaNota();
        while (actual != null) {
            todos.add(actual.dato);
            actual = actual.siguiente;
        }

        int total = todos.size();
        int inicio = Math.max(0, total - 5);
        int pos = 1;
        for (int i = inicio; i < total; i++) {
            Alumno a = todos.get(i);
            System.out.printf("  %-4d  %-7.2f  %-12d  %-25s  %-6s  %s%n",
                    pos++, a.getNota(), a.getCarnet(), a.getNombre(),
                    a.getCodigoCurso(), a.getSeccion());
        }
        System.out.println();
    }

    public static void mostrarPromedios(Map<String, ListaEnlazada> listas) {
        encabezado("PROMEDIO DE NOTAS POR CURSO Y SECCION");
        System.out.printf("  %-10s  %-6s  %-8s  %-10s  %s%n",
                "Codigo", "Sec", "Alumnos", "Promedio", "Visual");
        separador(65);

        double promedioGlobal = 0;
        int totalAlumnos = 0;

        for (Map.Entry<String, ListaEnlazada> entry : listas.entrySet()) {
            String[] partes = entry.getKey().split("-", 2);
            String curso   = partes[0];
            String seccion = partes.length > 1 ? partes[1] : "?";
            ListaEnlazada lista = entry.getValue();

            double prom = lista.getPromedio();
            int n = lista.getTamanio();
            promedioGlobal += prom * n;
            totalAlumnos += n;

            String barra = barraPromedio(prom, 100, 20);
            System.out.printf("  %-10s  %-6s  %-8d  %-10.2f  %s%n",
                    curso, seccion, n, prom, barra);
        }
        separador(65);
        if (totalAlumnos > 0) {
            System.out.printf("  Promedio general: %.2f  (Total: %d alumnos)%n%n",
                    promedioGlobal / totalAlumnos, totalAlumnos);
        }
    }

    private static String barraPromedio(double valor, double maximo, int ancho) {
        int lleno = (int)(valor / maximo * ancho);
        lleno = Math.max(0, Math.min(lleno, ancho));
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < ancho; i++) sb.append(i < lleno ? "#" : ".");
        sb.append("]");
        return sb.toString();
    }

    public static void encabezado(String titulo) {
        System.out.println();
        System.out.println("  +========================================================+");
        System.out.printf ("  |  %-54s|%n", titulo);
        System.out.println("  +========================================================+");
        System.out.println();
    }

    private static void subEncabezado(String texto) {
        System.out.println("  +-- " + texto + " " + "-".repeat(Math.max(0, 52 - texto.length())) + "+");
    }

    public static void separador(int ancho) {
        System.out.println("  " + "-".repeat(ancho));
    }
}
