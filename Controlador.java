public class Controlador {
    private CentroEventos centro;

    public Controlador(CentroEventos centro) {
        this.centro = centro;
        centro.agregarSalon(new Salon("CIT-201", "Pequeño", 50, 150.00));
        centro.agregarSalon(new Salon("CIT-202", "Mediano", 120, 300.00));
        centro.agregarSalon(new Salon("CIT-303", "Grande", 300, 600.00));
        centro.agregarSalon(new Salon("CIT-304", "Pequeño", 60, 175.00));
    }

    public boolean agregarEvento(Evento evento) {
        return centro.agregarEvento(evento);
    }

    public boolean asignarSalonAEvento(String numeroSalon, int indiceEvento) {
        return centro.asignarSalonAEvento(numeroSalon, indiceEvento);
    }

    public Salon[] getSalones() {
        return centro.getSalones();
    }

    public int getIndiceSalones() {
        return centro.getIndiceSalones();
    }

    public Evento[] getEventosPendientes() {
        return centro.getEventosPendientes();
    }

    public int getIndiceEventos() {
        return centro.getIndiceEventos();
    }
}