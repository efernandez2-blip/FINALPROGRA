package proyecto3;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static String       rutaArchivo   = null;
    private static List<Alumno> alumnosCrudos = null;
    private static GestorListas gestor        = null;

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("  Seleccione una opcion: ");
            procesarOpcion(opcion);
        } while (opcion != 8);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("  +========================================================+");
        System.out.println("  |       PROYECTO 3 - LISTA ENLAZADA ORDENADA             |");
        System.out.println("  +========================================================+");
        System.out.println("  |  1. Establecer y visualizar archivo de datos            |");
        System.out.println("  |  2. Cargar datos a las listas (con simulacion)          |");
        System.out.println("  |  3. Visualizar: Ascendente por Nombre (por seccion)     |");
        System.out.println("  |  4. Visualizar: Ascendente por Carnet (por seccion)     |");
        System.out.println("  |  5. Visualizar: Descendente por Nota (global+simul.)    |");
        System.out.println("  |  6. Visualizar: Top 5 notas altas / bajas              |");
        System.out.println("  |  7. Visualizar: Promedio por seccion                   |");
        System.out.println("  |  8. Salir                                               |");
        System.out.println("  +========================================================+");
        System.out.println("  Archivo : " + (rutaArchivo != null ? rutaArchivo : "(sin definir)"));
        System.out.println("  Listas  : " + (gestor != null
                ? gestor.getTotalAlumnos() + " alumno(s) cargado(s)"
                : "(no cargadas)"));
    }

    private static void procesarOpcion(int opcion) {
        switch (opcion) {

            case 1 -> {
                if (rutaArchivo == null) {
                    System.out.print("\n  Ingrese el nombre/ruta del archivo de datos: ");
                    rutaArchivo = sc.nextLine().trim();
                } else {
                    System.out.println("\n  Archivo actual: " + rutaArchivo);
                    System.out.print("  Desea cambiar el archivo? (s/n): ");
                    String resp = sc.nextLine().trim().toLowerCase();
                    if (resp.equals("s")) {
                        System.out.print("  Nuevo archivo: ");
                        rutaArchivo = sc.nextLine().trim();
                        alumnosCrudos = null;
                        gestor = null;
                    }
                }

                if (!ManejadorArchivo.existeArchivo(rutaArchivo)) {
                    System.out.println("\n  [ERROR] El archivo \"" + rutaArchivo + "\" no existe.");
                    rutaArchivo = null;
                    break;
                }

                try {
                    List<String> lineas = ManejadorArchivo.leerLineasOriginales(rutaArchivo);
                    Visualizador.mostrarArchivoOriginal(lineas);
                    alumnosCrudos = ManejadorArchivo.leerAlumnos(rutaArchivo);
                } catch (Exception e) {
                    System.out.println("\n  [ERROR] No se pudo leer el archivo: " + e.getMessage());
                }
            }

            case 2 -> {
                if (!verificarArchivoCargado()) break;

                if (gestor != null) {
                    System.out.print("\n  Las listas ya estan cargadas. Recargar? (s/n): ");
                    String resp = sc.nextLine().trim().toLowerCase();
                    if (!resp.equals("s")) break;
                }

                try {
                    if (alumnosCrudos == null) {
                        alumnosCrudos = ManejadorArchivo.leerAlumnos(rutaArchivo);
                    }
                    gestor = new GestorListas();
                    Simulacion.simularCarga(alumnosCrudos, gestor);
                    System.out.println("  [OK] Listas cargadas correctamente.");
                    System.out.println("  Total de alumnos: " + gestor.getTotalAlumnos());
                    System.out.println("  Grupos (curso-seccion): " + gestor.getListasGrupales().size());
                } catch (Exception e) {
                    System.out.println("\n  [ERROR] " + e.getMessage());
                }
            }

            case 3 -> {
                if (!verificarListasCargadas()) break;
                Visualizador.mostrarPorNombre(gestor.getListasGrupales());
                pausarEnter();
            }

            case 4 -> {
                if (!verificarListasCargadas()) break;
                Visualizador.mostrarPorCarnet(gestor.getListasGrupales());
                pausarEnter();
            }

            case 5 -> {
                if (!verificarListasCargadas()) break;
                Simulacion.simularOrdenamientoNota(gestor);
                Visualizador.mostrarPorNota(gestor.getListaGlobal());
                pausarEnter();
            }

            case 6 -> {
                if (!verificarListasCargadas()) break;
                Visualizador.mostrarExtremosNotas(gestor.getListaGlobal());
                pausarEnter();
            }

            case 7 -> {
                if (!verificarListasCargadas()) break;
                Visualizador.mostrarPromedios(gestor.getListasGrupales());
                pausarEnter();
            }

            case 8 -> {
                System.out.println("\n  Hasta luego!\n");
            }

            default -> System.out.println("\n  Opcion invalida. Intente de nuevo.");
        }
    }

    private static boolean verificarArchivoCargado() {
        if (rutaArchivo == null) {
            System.out.println("\n  [!] Primero debe establecer el archivo (Opcion 1).");
            return false;
        }
        if (!ManejadorArchivo.existeArchivo(rutaArchivo)) {
            System.out.println("\n  [!] El archivo no existe. Use la Opcion 1.");
            rutaArchivo = null;
            return false;
        }
        return true;
    }

    private static boolean verificarListasCargadas() {
        if (gestor == null || gestor.estaVacio()) {
            System.out.println("\n  [!] Las listas no han sido cargadas. Use la Opcion 2.");
            return false;
        }
        return true;
    }

    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String linea = sc.nextLine().trim();
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un numero valido.");
            }
        }
    }

    private static void pausarEnter() {
        System.out.print("  Presione ENTER para volver al menu...");
        sc.nextLine();
    }
}
