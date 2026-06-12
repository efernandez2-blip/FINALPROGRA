package proyecto3;

import java.io.Serializable;

public class Alumno implements Serializable {
    private static final long serialVersionUID = 1L;

    private long carnet;
    private String nombre;
    private String codigoCurso;
    private String seccion;
    private double nota;

    public Alumno(long carnet, String nombre, String codigoCurso, String seccion, double nota) {
        this.carnet = carnet;
        this.nombre = nombre.trim();
        this.codigoCurso = codigoCurso.trim();
        this.seccion = seccion.trim();
        this.nota = nota;
    }

    public long getCarnet()          { return carnet; }
    public String getNombre()        { return nombre; }
    public String getCodigoCurso()   { return codigoCurso; }
    public String getSeccion()       { return seccion; }
    public double getNota()          { return nota; }

    /** Clave compuesta curso+seccion para agrupar listas */
    public String getClave() {
        return codigoCurso + "-" + seccion;
    }

    @Override
    public String toString() {
        return String.format("%-12d %-25s %-8s %-6s %.2f",
                carnet, nombre, codigoCurso, seccion, nota);
    }
}
