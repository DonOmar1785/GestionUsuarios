package modelo;

public class Evidencia {

    private int id;
    private String nombreEstudiante;
    private String nombreEvidencia;
    private String descripcion;
    private String fechaCarga;
    private String archivo;

    public Evidencia() {
    }

    public Evidencia(int id,
                      String nombreEstudiante,
                      String nombreEvidencia,
                      String descripcion,
                      String fechaCarga,
                      String archivo) {

        this.id = id;
        this.nombreEstudiante = nombreEstudiante;
        this.nombreEvidencia = nombreEvidencia;
        this.descripcion = descripcion;
        this.fechaCarga = fechaCarga;
        this.archivo = archivo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public String getNombreEvidencia() {
        return nombreEvidencia;
    }

    public void setNombreEvidencia(String nombreEvidencia) {
        this.nombreEvidencia = nombreEvidencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(String fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }
}