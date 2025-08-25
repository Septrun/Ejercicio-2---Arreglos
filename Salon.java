public class Salon {
    private String numero;
    private String tipo;
    private int capacidadMaxima;
    private double costoHora;
    private boolean disponible;
    private Evento eventoAsignado;

    public Salon(String numero, String tipo, int capacidadMaxima, double costoHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidadMaxima = capacidadMaxima;
        this.costoHora = costoHora;
        this.disponible = true;
        this.eventoAsignado = null;
    }

    // Getters y setters
    public String getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public double getCostoHora() { return costoHora; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public Evento getEventoAsignado() { return eventoAsignado; }
    public void setEventoAsignado(Evento eventoAsignado) { this.eventoAsignado = eventoAsignado; }
}