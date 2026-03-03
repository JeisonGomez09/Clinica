import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<Paciente> lstpacientes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);


        int opcion;
        do {
            System.out.println("\n==============================");
            System.out.println("Sistema de Clinica");
            System.out.println("==============================");
            System.out.println("1. Crear paciente");
            System.out.println("2. Buscar paciente");
            System.out.println("3. Modificar edad");
            System.out.println("4. Modificar peso");
            System.out.println("5. Modificar presion");
            System.out.println("6. Cambiar estado");
            System.out.println("7. Mostrar información");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            while (!sc.hasNextInt()) {
                System.out.print("Opción inválida. Ingresa un número: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion){
                case 1:
                    System.out.println("\n--- Crear paciente ---");

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();

                    System.out.print("Edad: ");
                    String edad = sc.nextLine().trim();

                    Double peso = null;
                    while (peso == null) {
                        System.out.print("Peso (Kg): ");
                        String pesoStr = sc.nextLine().trim();
                        try {
                            peso = Double.parseDouble(pesoStr);
                            if (peso <= 0) {
                                System.out.println("⚠ El peso debe ser mayor que 0.");
                                peso = null;
                            }
                        } catch (Exception e) {
                            System.out.println("⚠ Ingrese un número válido (ej: 5.2)");
                        }
                    }

                    System.out.print("Presion arterial: ");
                    double presionArterial = sc.nextDouble();

                    Paciente nuevopaciente = new Paciente();
                    lstpacientes.add(nuevopaciente);

                    System.out.println("Paciente creado exitosamente");
                    break;

                case 2:
                    if (lstpacientes.isEmpty()) {
                        System.out.println("No hay mascotas registradas.");
                        break;
                    }

                    System.out.print("Ingrese el nombre del paciente a buscar: ");
                    String nombreBuscar = sc.nextLine();

                    Paciente pacienteEncontrado = null;

                    for (Paciente m : lstpacientes) {
                        if (m.getNombre().equalsIgnoreCase(nombreBuscar)) {
                            pacienteEncontrado = m;
                            break;
                        }
                    }

                    if (pacienteEncontrado == null) {
                        System.out.println("No se encontró la mascota.");
                        break;
                    }

                    break;

                case 3:

                    break;

                case 4:

                    break;

                case 5:

                    break;



            }


        } while (opcion != 0);

        sc.close();
    }
}