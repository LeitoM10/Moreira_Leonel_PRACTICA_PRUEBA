import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del huésped: ");
        String nombre = sc.nextLine();

        System.out.print("Número de noches: ");
        int noches = sc.nextInt();

        System.out.println("Tipo de habitación:");
        System.out.println("1. Simple");
        System.out.println("2. Suite");
        System.out.println("3. Familiar");
        int opcion = sc.nextInt();

        System.out.print("Servicios adicionales ($): ");
        double servicios = sc.nextDouble();

        if (opcion == 1) {
            Habitacion h = new HabitacionSimple("H1", noches);
            Reserva r = new Reserva(nombre, h, servicios);
            r.generarFactura();

        } else if (opcion == 2) {
            Habitacion h = new Suite("H2", noches);
            Reserva r = new Reserva(nombre, h, servicios);
            r.generarFactura();

        } else if (opcion == 3) {
            System.out.print("Número de personas: ");
            int personas = sc.nextInt();
            Habitacion h = new HabitacionFamiliar("H3", noches, personas);
            Reserva r = new Reserva(nombre, h, servicios);
            r.generarFactura();

        } else {
            System.out.println("Opción inválida");
        }
    }
}