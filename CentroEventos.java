public class CentroEventos {
    private Salon[] salones;
    private Evento[] eventosPendientes;
    private int indiceSalones;
    private int indiceEventos;

    private static final int MaxSalones = 10;
    private static final int MaxEventos = 20;

    public CentroEventos() {
        salones = new Salon[MaxSalones];
        eventosPendientes = new Evento[MaxEventos ];
        indiceSalones = 0;
        indiceEventos = 0;
    }

    public void agregarSalon(Salon salon) {
        if (indiceSalones < MaxSalones) {
            salones[indiceSalones++] = salon;
        }
    }

    public boolean agregarEvento(Evento evento) {
        if (indiceEventos < MaxSalones) {
            eventosPendientes[indiceEventos++] = evento;
            return true;
        }
        return false;
    }

    public Salon buscarSalon(String numero) {
        for (int i = 0; i < indiceSalones; i++) {
            if (salones[i].getNumero().equals(numero)) {
                return salones[i];
            }
        }
        return null;
    }

    public boolean asignarSalonAEvento(String numeroSalon, int indiceEvento) {
        if (indiceEvento >= 0 && indiceEvento < indiceEventos) {
            Salon salon = buscarSalon(numeroSalon);
            Evento evento = eventosPendientes[indiceEvento];
            if (salon != null && salon.isDisponible()) {
                if (!evento.isDepositoPagado()) {
                    return false;
                }
                if (evento.getNumeroAsistentes() > salon.getCapacidadMaxima()) {
                    return false;
                }
                if (salon.getTipo().equals("Grande") && !evento.isEsVIP()) {
                    return false;
                }

                salon.setDisponible(false);
                salon.setEventoAsignado(evento);
                eliminarEventoPendiente(indiceEvento);
                return true;
            }
        }
        return false;
    }

    private void eliminarEventoPendiente(int indice) {
        if (indice >= 0 && indice < indiceEventos) {
            for (int i = indice; i < indiceEventos - 1; i++) {
                eventosPendientes[i] = eventosPendientes[i + 1];
            }
            eventosPendientes[indiceEventos - 1] = null;
            indiceEventos--;
        }
    }

    public Evento[] getEventosPendientes() { return eventosPendientes; }
    public int getIndiceEventos() { return indiceEventos; }
    public Salon[] getSalones() { return salones; }
    public int getIndiceSalones() { return indiceSalones; }
}