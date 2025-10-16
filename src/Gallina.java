// Gallina.java
public class Gallina {
    private final String idGallina;
    private int edad;
    private int huevosPuestos;

    public Gallina(String idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = Math.max(0, edad);
        this.huevosPuestos = 0;
    }

    public void ponerHuevo() {
        huevosPuestos++;
    }

    public void envejecer() {
        edad++;
    }

    public void mostrarEstado() {
        System.out.printf("Gallina %s | Edad: %d | Huevos puestos: %d%n",
                idGallina, edad, huevosPuestos);
    }

    // Getters
    public String getIdGallina() { return idGallina; }
    public int getEdad() { return edad; }
    public int getHuevosPuestos() { return huevosPuestos; }
}
