// Main.java (ejecución de las tareas)
public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1) Registro de Estudiantes ===");
        Estudiante est = new Estudiante("María", "Gómez", "3A", 7.5);
        est.mostrarInfo();
        est.subirCalificacion(1.0); // sube a 8.5
        est.mostrarInfo();
        est.bajarCalificacion(2.0); // baja a 6.5
        est.mostrarInfo();

        System.out.println("\n=== 2) Registro de Mascotas ===");
        Mascota m = new Mascota("Roco", "Perro", 3);
        m.mostrarInfo();
        m.cumplirAnios();
        m.cumplirAnios();
        m.mostrarInfo();

        System.out.println("\n=== 3) Encapsulamiento con Libro ===");
        Libro libro = new Libro("El Mundo", "A. Autor", 2010);
        libro.mostrarInfo();
        // intento inválido:
        boolean ok = libro.setAnioPublicacion(3000); // inválido, mensaje en consola
        System.out.println("Intento cambiar a 3000 => " + (ok ? "OK" : "FALLÓ"));
        // intento válido:
        ok = libro.setAnioPublicacion(2018);
        System.out.println("Intento cambiar a 2018 => " + (ok ? "OK" : "FALLÓ"));
        libro.mostrarInfo();

        System.out.println("\n=== 4) Gestión de Gallinas ===");
        Gallina g1 = new Gallina("G-001", 1);
        Gallina g2 = new Gallina("G-002", 2);
        g1.ponerHuevo();
        g1.ponerHuevo();
        g2.envejecer();
        g2.ponerHuevo();
        g1.envejecer();
        g1.mostrarEstado();
        g2.mostrarEstado();

        System.out.println("\n=== 5) Simulación de Nave Espacial ===");
        NaveEspacial nave = new NaveEspacial("Odisea", 50.0, 100.0);
        nave.mostrarEstado();
        // intentar avanzar sin recargar (ok según combustible inicial)
        System.out.println("Intento avanzar 60 unidades (debería fallar si no hay suficiente):");
        nave.avanzar(60.0); // debería fallar (50 < 60)
        System.out.println("Recargando 40 unidades...");
        nave.recargarCombustible(40.0); // 50 + 40 -> 90 (dentro del máximo)
        System.out.println("Intento despegar:");
        nave.despegar(); // consume 10
        System.out.println("Intento avanzar 60 unidades (ahora debería tener combustible suficiente):");
        nave.avanzar(60.0); // consume 60
        nave.mostrarEstado();
    }
}
