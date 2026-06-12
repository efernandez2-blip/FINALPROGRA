package proyecto3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Maneja la lectura del archivo CSV de texto y la
 * serializacion/deserializacion binaria de objetos Alumno.
 */
public class ManejadorArchivo {

    /**
     * Lee el archivo CSV original y devuelve la lista de lineas en bruto
     * para mostrar el contenido original (Opcion 1).
     */
    public static List<String> leerLineasOriginales(String rutaArchivo) throws IOException {
        List<String> lineas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        }
        return lineas;
    }

    /**
     * Lee el archivo CSV y devuelve objetos Alumno parseados.
     * Formato esperado: Carnet, Nombre, CodigoCurso, Seccion, Nota
     */
    public static List<Alumno> leerAlumnos(String rutaArchivo) throws IOException {
        List<Alumno> alumnos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                try {
                    // Separar por coma, con cuidado de que el nombre puede tener espacios
                    // Formato: Carnet, Nombre, Codigo, Seccion, Nota
                    int primeraComa = linea.indexOf(',');
                    int ultimaComa  = linea.lastIndexOf(',');
                    int penultimaComa = linea.lastIndexOf(',', ultimaComa - 1);
                    int antepenultimaComa = linea.lastIndexOf(',', penultimaComa - 1);

                    long   carnet      = Long.parseLong(linea.substring(0, primeraComa).trim());
                    String nombre      = linea.substring(primeraComa + 1, antepenultimaComa).trim();
                    String codigo      = linea.substring(antepenultimaComa + 1, penultimaComa).trim();
                    String seccion     = linea.substring(penultimaComa + 1, ultimaComa).trim();
                    double nota        = Double.parseDouble(linea.substring(ultimaComa + 1).trim());

                    alumnos.add(new Alumno(carnet, nombre, codigo, seccion, nota));
                } catch (Exception e) {
                    System.out.println("  [!] Error en linea " + numeroLinea + ": " + linea);
                }
            }
        }
        return alumnos;
    }

    /**
     * Serializa la lista de alumnos en un archivo binario .dat
     */
    public static void serializarAlumnos(List<Alumno> alumnos, String rutaBinario) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(rutaBinario)))) {
            for (Alumno a : alumnos) {
                oos.writeObject(a);
            }
        }
    }

    /**
     * Deserializa alumnos desde el archivo binario .dat
     */
    public static List<Alumno> deserializarAlumnos(String rutaBinario) throws IOException {
        List<Alumno> alumnos = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(rutaBinario)))) {
            while (true) {
                try {
                    Alumno a = (Alumno) ois.readObject();
                    alumnos.add(a);
                } catch (EOFException e) {
                    break;
                } catch (ClassNotFoundException e) {
                    System.out.println("Error deserializando: " + e.getMessage());
                }
            }
        }
        return alumnos;
    }

    /** Verifica si un archivo existe */
    public static boolean existeArchivo(String ruta) {
        return new File(ruta).exists();
    }
}
