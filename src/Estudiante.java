// Estudiante.java
public class Estudiante {
    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion; // rango: 0.0 - 10.0

    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        setCalificacion(calificacion);
    }

    public void mostrarInfo() {
        System.out.printf("Estudiante: %s %s | Curso: %s | Calificación: %.2f%n",
                nombre, apellido, curso, calificacion);
    }

    public void subirCalificacion(double puntos) {
        setCalificacion(this.calificacion + puntos);
    }

    public void bajarCalificacion(double puntos) {
        setCalificacion(this.calificacion - puntos);
    }

    // Encapsulamiento simple para calificación con validación
    public double getCalificacion() {
        return calificacion;
    }

    private void setCalificacion(double calificacion) {
        if (calificacion < 0.0) calificacion = 0.0;
        if (calificacion > 10.0) calificacion = 10.0;
        this.calificacion = calificacion;
    }

    // Getters para otros atributos (opcionales)
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCurso() { return curso; }
}
