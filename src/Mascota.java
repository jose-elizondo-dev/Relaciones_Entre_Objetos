public class Mascota {
    private String nombre;
    private String especie;
    private int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void jugar() {
        System.out.println(nombre + " (" + especie + ", " + edad + " años) está jugando felizmente con su dueño.");
    }

    public String getNombre() {
        return nombre;
    }
}