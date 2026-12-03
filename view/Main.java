import java.util.Scanner;

public class Main {

    private static VehicleList vehicleList = new VehicleList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean continuar = true;

        while (continuar) {
            showMainMenu();
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    createVehicle();
                    break;
                case 2:
                    showAllVehicles();
                    break;
                case 3:
                    consultById();
                    break;
                case 4:
                    showTotal();
                    break;
                case 5:
                    continuar = false;
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        }

        scanner.close();
    }

    private static void showMainMenu() {
        System.out.println();
        System.out.println("=== Servicios de Transporte ===");
        System.out.println("1. Crear servicio");
        System.out.println("2. Mostrar todos");
        System.out.println("3. Consultar por ID");
        System.out.println("4. Total de tarifas");
        System.out.println("5. Salir");
        System.out.print("Opción: ");
    }

    private static void createVehicle() {
        System.out.println();
        System.out.println("--- Tipo de servicio ---");
        System.out.println("1. Taxi");
        System.out.println("2. Train");
        System.out.println("3. Boat");
        System.out.println("4. Bus");
        System.out.println("5. Airplane");
        System.out.print("Tipo: ");
        int tipo = scanner.nextInt();

        try {
            Vehicle v = null;

            switch (tipo) {
                case 1:
                    System.out.print("Distancia en km: ");
                    v = new Taxi(scanner.nextFloat());
                    break;
                case 2:
                    System.out.print("Distancia en km: ");
                    v = new Train(scanner.nextFloat());
                    break;
                case 3:
                    System.out.print("Distancia en km: ");
                    v = new Boat(scanner.nextFloat());
                    break;
                case 4:
                    System.out.print("Número de pasajeros: ");
                    v = new Bus(scanner.nextFloat());
                    break;
                case 5:
                    System.out.print("Kilos de equipaje: ");
                    v = new Airplane(scanner.nextFloat());
                    break;
                default:
                    System.out.println("Tipo inválido.");
                    return;
            }

            vehicleList.addVehicle(v);
            System.out.println("Servicio agregado con ID: " + v.getId());

        } catch (IllegalArgumentException e) {
            System.out.println("Dato inválido: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("Operación inválida: " + e.getMessage());
        }
    }

    private static void showAllVehicles() {
        System.out.println();
        if (vehicleList.getCount() == 0) {
            System.out.println("No hay servicios almacenados.");
            return;
        }
        System.out.println("--- Servicios almacenados ---");
        for (int i = 0; i < vehicleList.getCount(); i++) {
            Vehicle v = vehicleList.getVehicles(i);
            System.out.println(formatVehicle(v));
        }
    }

    private static void consultById() {
        System.out.println();
        System.out.print("ID a consultar: ");
        int id = scanner.nextInt();
        try {
            Vehicle v = vehicleList.getVehicleById(id);
            System.out.println(formatVehicle(v));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void showTotal() {
        System.out.println();
        System.out.println("Total de tarifas acumuladas: " + vehicleList.getTotalFare());
    }

    private static String formatVehicle(Vehicle v) {

        // Importante: chequear más específico primero (Boat antes que Train antes que Taxi)
        if (v instanceof Boat) {
            Boat b = (Boat) v;
            return "Boat | id=" + b.getId()
                    + " | distancia=" + b.getTripDistance() + " km"
                    + " | tarifa=" + b.fareCalculus();

        } else if (v instanceof Train) {
            Train t = (Train) v;
            return "Train | id=" + t.getId()
                    + " | distancia=" + t.getTripDistance() + " km"
                    + " | tarifa=" + t.fareCalculus();

        } else if (v instanceof Taxi) {
            Taxi t = (Taxi) v;
            return "Taxi | id=" + t.getId()
                    + " | distancia=" + t.getTripDistance() + " km"
                    + " | tarifa=" + t.fareCalculus();

        } else if (v instanceof Airplane) {
            Airplane a = (Airplane) v;
            return "Airplane | id=" + a.getId()
                    + " | equipaje=" + a.getUnits() + " kg"
                    + " | tarifa=" + a.fareCalculus();

        } else if (v instanceof Bus) {
            Bus b = (Bus) v;
            return "Bus | id=" + b.getId()
                    + " | pasajeros=" + b.getUnits()
                    + " | tarifa=" + b.fareCalculus();

        } else {
            return "Vehículo desconocido";
        }
    }
}
