package ejerGestorProveedores;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- SISTEMA DE GESTIÓN ---");
        ClienteEmpresa cliente = null;

        while (cliente == null) {
            try {
                System.out.print("Nombre de la Empresa Cliente: ");
                String nombreEmpresa = sc.nextLine();
                cliente = new ClienteEmpresa(nombreEmpresa);
            } catch (GestionException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }

        int op = 0;
        do {
            System.out.println("\n" + Util.separador());
            System.out.println("MENÚ:");
            System.out.println("1. Contratar Proveedor");
            System.out.println("2. Listar Contratos y Gastos");
            System.out.println("3. Verificar Tipo de Proveedor");
            System.out.println("4. Cancelar Contrato");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            try {

                String input = sc.nextLine();
                if (input.isEmpty()) continue;
                op = Integer.parseInt(input);

                switch(op) {
                    case 1:
                        registrar(cliente);
                        break;
                    case 2:
                        System.out.println(Util.generarReporte(cliente));
                        break;
                    case 3:
                        System.out.print("Tipo a buscar (Cloud/SaaS/Pasarela de Pago): ");
                        String t = sc.nextLine();
                        boolean existe = Util.verificarTipo(cliente, t);
                        System.out.println(existe ? "SÍ tiene ese servicio." : "NO tiene ese servicio o no existe.");
                        break;
                    case 4:
                        cancelar(cliente);
                        break;
                    case 5:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción incorrecta.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes ingresar una opción numérica válida.");
            }

        } while (op != 5);
    }

    private static void registrar(ClienteEmpresa cliente) {
        try {
            System.out.print("Nombre Proveedor: ");
            String n = sc.nextLine();
            System.out.print("País: ");
            String p = sc.nextLine();

            System.out.println("Tipos: 1. Cloud | 2. SaaS | 3. Pasarela");
            System.out.print("Seleccione tipo: ");
            int tipo = Integer.parseInt(sc.nextLine());

            System.out.print("Precio Mensual: ");
            double precio = Double.parseDouble(sc.nextLine());

            System.out.print("Meses contrato: ");
            int meses = Integer.parseInt(sc.nextLine());

            Util.procesarContratacion(cliente, n, p, tipo, precio, meses);

            System.out.println("Proveedor registrado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error de formato: Asegúrese de ingresar números en Tipo, Precio y Meses.");
        } catch (GestionException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelar(ClienteEmpresa cliente) {
        System.out.print("Nombre del proveedor a cancelar: ");
        String nombre = sc.nextLine();
        boolean encontrado = false;

        for(Proveedor prov : cliente.getProveedores()) {
            if(prov.getNombre().equalsIgnoreCase(nombre)) {
                if(prov.getContrato() != null) {
                    prov.getContrato().cancelar();
                    System.out.println("✅ Contrato cancelado.");
                } else {
                    System.out.println("Este proveedor no tiene contrato activo.");
                }
                encontrado = true;
                break;
            }
        }
        if(!encontrado) System.out.println("Proveedor no encontrado.");
    }
}