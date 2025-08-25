import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CentroEventos centro = new CentroEventos();
        Controlador controlador = new Controlador(centro);

        int opcion;
        do {
            System.out.println("\nBienvenido a la reservación de salones");
            System.out.println("1. Agregar solicitud de reserva de evento");
            System.out.println("2. Asignar salón a un evento pendiente");
            System.out.println("3. Mostrar salones disponibles");
            System.out.println("4. Mostrar eventos en lista de espera");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    scanner.nextLine();
                    System.out.println("\nSolicitud de reservacion");
                    System.out.print("Nombre del evento: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Encargado: ");
                    String encargado = scanner.nextLine();
                    System.out.print("Tipo de evento: ");
                    String tipoEvento = scanner.nextLine();
                    System.out.print("Fecha (dd/mm/aaaa): ");
                    String fecha = scanner.nextLine();
                    System.out.print("Horario (hh:mm): ");
                    String horario = scanner.nextLine();
                    System.out.print("Número de asistentes: ");
                    int asistentes = scanner.nextInt();
                    System.out.print("¿Se ha pagado el depósito? (true/false): ");
                    boolean deposito = scanner.nextBoolean();
                    System.out.print("¿Es un evento VIP? (true/false): ");
                    boolean esVIP = scanner.nextBoolean();

                    Evento nuevoEvento = new Evento(nombre, encargado, tipoEvento, fecha, horario, asistentes, deposito, esVIP);
                    if (controlador.agregarEvento(nuevoEvento)) {
                        System.out.println("Su Solicitud de reserva fue recibida y se encuentra en lista de espera.");
                    } else {
                        System.out.println("La lista de espera está llena. No se puede recibir la solicitud.");
                    }
                    break;
                case 2:
                    System.out.println("\nEventos en la lista de espera");
                    Evento[] eventos = controlador.getEventosPendientes();
                    int cantidadEventos = controlador.getIndiceEventos();
                    if (cantidadEventos == 0) {
                        System.out.println("No hay eventos en la lista de espera.");
                        break;
                    }
                    for (int i = 0; i < cantidadEventos; i++) {
                        Evento e = eventos[i];
                        if (e != null) {
                            System.out.println("ID: " + i + " | Evento: " + e.getNombre() + " | Encargado: " + e.getEncargado() + " | Tipo: " + e.getTipoEvento() + " | Fecha: " + e.getFecha());
                        }
                    }

                    System.out.print("Ingrese el ID del evento a asignar: ");
                    int indiceEvento = scanner.nextInt();
                    
                    System.out.println("\nSalones registrados");
                    Salon[] salones = controlador.getSalones();
                    int cantidadSalones = controlador.getIndiceSalones();
                    if (cantidadSalones == 0) {
                        System.out.println("No hay salones registrados.");
                        break;
                    }
                    for (int i = 0; i < cantidadSalones; i++) {
                        Salon s = salones[i];
                        System.out.println("No.: " + s.getNumero() + " | Tipo: " + s.getTipo() + " | Capacidad: " + s.getCapacidadMaxima() + " | Costo/hr: $" + s.getCostoHora() + " | Disponible: " + (s.isDisponible() ? "Sí" : "No"));
                    }
                    
                    scanner.nextLine();
                    System.out.print("Ingrese el número del salón a asignar: ");
                    String numeroSalon = scanner.nextLine();

                    if (controlador.asignarSalonAEvento(numeroSalon, indiceEvento)) {
                        System.out.println("El salón fue asignado exitosamente al evento.");
                    } else {
                        System.out.println("Lo sentimos. No fue posible asignar el salón. Verifique que el salón esté disponible.");
                    }
                    break;
                case 3:
                    System.out.println("\nSalones registrados");
                    Salon[] salonesCase3 = controlador.getSalones();
                    int cantidadSalonesCase3 = controlador.getIndiceSalones();
                    if (cantidadSalonesCase3 == 0) {
                        System.out.println("No hay salones registrados.");
                        break;
                    }
                    for (int i = 0; i < cantidadSalonesCase3; i++) {
                        Salon s = salonesCase3[i];
                        System.out.println("No.: " + s.getNumero() + " | Tipo: " + s.getTipo() + " | Capacidad: " + s.getCapacidadMaxima() + " | Costo/hr: $" + s.getCostoHora() + " | Disponible: " + (s.isDisponible() ? "Sí" : "No"));
                    }
                    break;
                case 4:
                    System.out.println("\nEventos en lista de espera");
                    Evento[] eventosCase4 = controlador.getEventosPendientes();
                    int cantidadEventosCase4 = controlador.getIndiceEventos();
                    if (cantidadEventosCase4 == 0) {
                        System.out.println("No hay eventos en la lista de espera.");
                        break;
                    }
                    for (int i = 0; i < cantidadEventosCase4; i++) {
                        Evento e = eventosCase4[i];
                        if (e != null) {
                            System.out.println("ID: " + i + " | Evento: " + e.getNombre() + " | Encargado: " + e.getEncargado() + " | Tipo: " + e.getTipoEvento() + " | Fecha: " + e.getFecha());
                        }
                    }
                    break;
                case 5:
                    System.out.println("Gracias por usar el programa. Feliz dia");
                    break;
                default:
                    System.out.println("Opcion invalida. Por favor, intente de nuevo.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}