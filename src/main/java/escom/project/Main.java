package escom.project;

import java.util.Scanner;
import java.util.Date;

public class Main {
    private static Scanner leer = new Scanner(System.in);
    private static Banco miBanco = new Banco();
    private static Sucursal sucursalActiva;

    public static void main(String[] args) {
        configuracionInicial();
        int opcion = 0;

        do {
            System.out.println("\n--- BIENVENIDO A ESCOM BANK ---");
            System.out.println("1. Autenticar Ejecutivo");
            System.out.println("2. Autenticar Cliente");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(leer.nextLine());

                switch (opcion) {
                    case 1:
                        if (sucursalActiva.autenticarEjecutivo()) {
                            menuEjecutivo();
                        }
                        break;
                    case 2:
                        if (sucursalActiva.autenticarCliente()) {
                            menuCliente();
                        }
                        break;
                    case 3:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (opcion != 3);
    }

    private static void configuracionInicial() {
        try {
            // Creamos un ejecutivo por defecto para poder entrar al sistema la primera vez
            Ejecutivo admin = new Ejecutivo("Admin", "Sistemas", "ESCOM", "Av. IPN", new Date(), 1234);
            sucursalActiva = new Sucursal(admin, "Unidad Zacatenco");
            miBanco.agregarSucursal(sucursalActiva);
        } catch (Exception e) {
            System.out.println("Error en configuración: " + e.getMessage());
        }
    }

    private static void menuEjecutivo() {
        int op = 0;
        do {
            System.out.println("\n--- PANEL DE CONTROL (EJECUTIVO) ---");
            System.out.println("1. Dar de alta Cliente");
            System.out.println("2. Eliminar Cliente");
            System.out.println("3. Generar Reporte de Clientes");
            System.out.println("4. Cerrar Sesión");
            System.out.print("Opción: ");
            op = Integer.parseInt(leer.nextLine());

            try {
                if (op == 1) {
                    System.out.print("Nombre: "); String n = leer.nextLine();
                    System.out.print("Ap. Paterno: "); String p = leer.nextLine();
                    System.out.print("Ap. Materno: "); String m = leer.nextLine();
                    System.out.print("Dirección: "); String d = leer.nextLine();
                    System.out.print("NIP para el cliente: "); int nip = Integer.parseInt(leer.nextLine());

                    Cliente c = new Cliente(n, p, m, d, new Date(), (Ejecutivo)sucursalActiva.getUsuarioAutenticado(), nip);
                    sucursalActiva.agregarCliente(c);
                    System.out.println("Cliente creado. ID: " + c.getMiId() + " Cuenta: " + c.getCuenta().getNumeroCuenta());
                }
                else if (op == 2) {
                    System.out.print("ID del cliente a eliminar: ");
                    long id = Long.parseLong(leer.nextLine());
                    sucursalActiva.eliminarCliente(id);
                    System.out.println("Cliente eliminado.");
                }
                else if (op == 3) {
                    sucursalActiva.generarReporteClientes("General");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 4);
    }

    private static void menuCliente() {
        int op = 0;
        Cliente actual = (Cliente) sucursalActiva.getUsuarioAutenticado();
        do {
            System.out.println("\n--- CAJERO AUTOMÁTICO ---");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Hacer Depósito");
            System.out.println("3. Hacer Retiro");
            System.out.println("4. Cerrar Sesión");
            System.out.print("Opción: ");
            op = Integer.parseInt(leer.nextLine());

            try {
                if (op == 1) {
                    System.out.println("Saldo actual: $" + actual.getCuenta().getMonto());
                } else if (op == 2) {
                    System.out.print("Monto a depositar: ");
                    double m = Double.parseDouble(leer.nextLine());
                    actual.getCuenta().hacerDeposito(m);
                } else if (op == 3) {
                    System.out.print("Monto a retirar: ");
                    double m = Double.parseDouble(leer.nextLine());
                    actual.getCuenta().hacerRetiro(m);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (op != 4);
    }
}