public class Evento {
    private String nombre;
    private String encargado;
    private String tipoEvento;
    private String fecha;
    private String horario;
    private boolean depositoPagado;
    private int numeroAsistentes;
    private boolean esVIP;

    public Evento(String nombre, String encargado, String tipoEvento, String fecha, String horario, int numeroAsistentes, boolean depositoPagado, boolean esVIP) {
        this.nombre = nombre;
        this.encargado = encargado;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horario = horario;
        this.numeroAsistentes = numeroAsistentes;
        this.depositoPagado = depositoPagado;
        this.esVIP = esVIP;
    }

    public String getNombre() { return nombre; }
    public String getEncargado() { return encargado; }
    public String getTipoEvento() { return tipoEvento; }
    public String getFecha() { return fecha; }
    public String getHorario() { return horario; }
    public boolean isDepositoPagado() { return depositoPagado; }
    public int getNumeroAsistentes() { return numeroAsistentes; }
    public boolean isEsVIP() { return esVIP; }
}