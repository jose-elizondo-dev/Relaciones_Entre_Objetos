import java.time.LocalDate;

class Persona {
    private String nombre;
    private String apellidos;
    private Pasaporte pasaporte;
    private Mascota mascota;

    public Persona(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public void sacarPasaporte(String numero, String nacionalidad) {
        LocalDate hoy = LocalDate.now();
        LocalDate fechaVencimiento = hoy.plusYears(5);
        this.pasaporte = new Pasaporte(numero, nacionalidad, hoy, fechaVencimiento);
        System.out.println(nombre + " " + apellidos + " ha sacado un pasaporte.");
    }

    public void tomarVuelo(String destino) {
        if (pasaporte != null && pasaporte.isEstaVigente()) {
            System.out.println(nombre + " " + apellidos + " toma un vuelo a " + destino + ".");
        } else {
            System.out.println(nombre + " " + apellidos + " no puede tomar el vuelo, ya que su pasaporte no está vigente.");
        }
    }

    public void adoptarMascota(Mascota mascota) {
        this.mascota = mascota;
        System.out.println(nombre + " " + apellidos + " ha adoptado a " + mascota.getNombre() + ".");
    }

    public void jugarConMascota() {
        if (mascota != null) {
            mascota.jugar();
        } else {
            System.out.println(nombre + " " + apellidos + " no tiene mascota para jugar.");
        }
    }

    public void soldar(String metal, MaquinaSoldar maquina) {
        System.out.println(nombre + " " + apellidos + " intenta soldar " + metal + "...");
        maquina.soldar(metal);
    }

}