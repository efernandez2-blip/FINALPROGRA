package proyecto3;

public class Simulacion {

    private static final int DELAY_MS = 400;

    public static void simularCarga(java.util.List<Alumno> alumnos, GestorListas gestor) {
        limpiarPantalla();
        System.out.println(colorCyan("+==============================================================+"));
        System.out.println(colorCyan("|      SIMULACION - CARGA DE DATOS A LISTA ENLAZADA           |"));
        System.out.println(colorCyan("+==============================================================+"));
        System.out.println();

        int total = alumnos.size();
        for (int i = 0; i < total; i++) {
            Alumno a = alumnos.get(i);
            gestor.insertar(a);

            limpiarPantalla();
            System.out.println(colorCyan("+==============================================================+"));
            System.out.println(colorCyan("|      SIMULACION - CARGA DE DATOS A LISTA ENLAZADA           |"));
            System.out.println(colorCyan("+==============================================================+"));
            System.out.printf("%n  Insertando registro %d / %d%n%n", i + 1, total);

            imprimirBarraProgreso(i + 1, total);
            System.out.println();

            System.out.println("  " + colorYellow(">> Nodo insertado:"));
            System.out.println("  " + dibujarNodo(a, true));
            System.out.println();

            System.out.println("  " + colorGreen("Estado de lista (orden por Nombre):"));
            dibujarListaParcial(gestor.getListaGlobal().getCabezaNombre(), a);
            System.out.println();

            pausa(DELAY_MS);
        }

        System.out.println();
        System.out.println(colorGreen("  [OK] Carga completada. " + total + " registros insertados."));
        System.out.println();
        pausarEnter();
    }

    public static void simularOrdenamientoNota(GestorListas gestor) {
        limpiarPantalla();
        System.out.println(colorCyan("+==============================================================+"));
        System.out.println(colorCyan("|    SIMULACION - LISTA ORDENADA DESCENDENTE POR NOTA         |"));
        System.out.println(colorCyan("+==============================================================+"));
        System.out.println();
        System.out.println("  Recorriendo la lista ordenada por nota...");
        System.out.println();

        Nodo actual = gestor.getListaGlobal().getCabezaNota();
        int pos = 1;
        while (actual != null) {
            System.out.println("  " + colorYellow("[" + pos + "]") + " " + dibujarNodoNota(actual.dato));
            if (actual.siguiente != null) {
                System.out.println("      " + colorGray("|"));
                System.out.println("      " + colorGray("v"));
            } else {
                System.out.println("      " + colorGray("null"));
            }
            pausa(DELAY_MS);
            actual = actual.siguiente;
            pos++;
        }
        System.out.println();
        pausarEnter();
    }

    private static String dibujarNodo(Alumno a, boolean esNuevo) {
        String reset = "\u001B[0m";
        String color = esNuevo ? "\u001B[33m" : "";
        return color +
               "+-------------------------------------+\n" +
               "  | Carnet : " + String.format("%-27s", a.getCarnet()) + "|\n" +
               "  | Nombre : " + String.format("%-27s", truncar(a.getNombre(), 27)) + "|\n" +
               "  | Curso  : " + String.format("%-10s", a.getCodigoCurso()) +
                  " Sec: " + String.format("%-10s", a.getSeccion()) + "|\n" +
               "  | Nota   : " + String.format("%-27.2f", a.getNota()) + "|\n" +
               "  +-------------------------------------+" + reset;
    }

    private static String dibujarNodoNota(Alumno a) {
        return String.format("[ Nota:%-5.2f | Carnet:%-12d | %-20s ]",
                a.getNota(), a.getCarnet(), truncar(a.getNombre(), 20));
    }

    private static void dibujarListaParcial(Nodo cabeza, Alumno recienInsertado) {
        final int MAX_MOSTRAR = 7;
        Nodo actual = cabeza;
        int count = 0;

        while (actual != null && count < MAX_MOSTRAR) {
            boolean esEste = actual.dato == recienInsertado;
            String marca = esEste ? colorYellow(" << NUEVO") : "";
            System.out.printf("  +------------------------------------------+%n");
            System.out.printf("  | %-10d | %-20s | %5.2f |%s%n",
                    actual.dato.getCarnet(),
                    truncar(actual.dato.getNombre(), 20),
                    actual.dato.getNota(),
                    marca);
            System.out.printf("  +------------------------------------------+%n");

            if (actual.siguiente != null) {
                System.out.println("                      |");
                System.out.println("                      v");
            } else {
                System.out.println("                    NULL");
            }
            actual = actual.siguiente;
            count++;
        }

        int restantes = 0;
        while (actual != null) { restantes++; actual = actual.siguiente; }
        if (restantes > 0) {
            System.out.println("  ... y " + restantes + " nodo(s) mas ...");
        }
    }

    private static void imprimirBarraProgreso(int actual, int total) {
        int barraAncho = 40;
        int lleno = (int)((double) actual / total * barraAncho);
        StringBuilder sb = new StringBuilder("  [");
        for (int i = 0; i < barraAncho; i++) {
            if (i < lleno) sb.append(colorGreen("#"));
            else sb.append(".");
        }
        sb.append("] ").append(String.format("%3d%%", (actual * 100 / total)));
        System.out.println(sb);
    }

    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void pausa(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void pausarEnter() {
        System.out.print("  Presione ENTER para continuar...");
        try { System.in.read(); new java.util.Scanner(System.in).nextLine(); }
        catch (Exception ignored) {}
    }

    private static String truncar(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 1) + "." : s;
    }

    private static String colorCyan(String s)   { return "\u001B[36m" + s + "\u001B[0m"; }
    private static String colorGreen(String s)  { return "\u001B[32m" + s + "\u001B[0m"; }
    private static String colorYellow(String s) { return "\u001B[33m" + s + "\u001B[0m"; }
    private static String colorGray(String s)   { return "\u001B[90m" + s + "\u001B[0m"; }
}
