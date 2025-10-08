//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Persona p1 = new Persona("Jose", "Elizondo Romero");
        Persona p2 = new Persona("Santiago", "Obando Campos");

        p1.sacarPasaporte("P123456", "Costarricense"); //valido
        //p2 no saca pasaporte entonces no puede viajar

        p1.tomarVuelo("España");//Valido
        p2.tomarVuelo("Italia");//No valido

        //Crear mascota compartida
        Mascota mascota = new Mascota("Firulais", "Perro", 3);
        p1.adoptarMascota(mascota);
        p2.adoptarMascota(mascota);

        p1.jugarConMascota();
        p2.jugarConMascota();

        //Crear maquina de soldar
        String[] metales = {"Hierro", "Aluminio", "Acero"};
        MaquinaSoldar maquina = new MaquinaSoldar("Miller Electric", "ME123X", 3500, metales);


        p1.soldar("Hierro", maquina);
        p1.soldar("Titanio", maquina);
    }
}