package ejerGestorProveedores;

import java.util.ArrayList;

public class Util {

    public static String formatearDinero(double cantidad) {
        return String.format("$%.2f", cantidad);
    }

    public static String separador() {
        return "--------------------------------------------------";
    }

    public static void procesarContratacion(ClienteEmpresa cliente, String nombre, String pais, int tipo, double precio, int meses) throws GestionException {

        for (Proveedor p : cliente.getProveedores()) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                throw new GestionException("Ya existe un proveedor registrado con el nombre '" + nombre + "'.");
            }
        }

        Proveedor nuevoProv = null;
        switch (tipo) {
            case 1: nuevoProv = new ProveedorCloud(nombre, pais); break;
            case 2: nuevoProv = new ProveedorSaaS(nombre, pais); break;
            case 3: nuevoProv = new ProveedorPasarelasPago(nombre, pais); break;
            default: throw new GestionException("Tipo de proveedor no válido (Use 1, 2 o 3).");
        }

        Contrato nuevoContrato = new Contrato(precio, meses);
        nuevoProv.asignarContrato(nuevoContrato);

        cliente.agregarProveedor(nuevoProv);

    }

    public static String generarReporte(ClienteEmpresa cliente) {
        ArrayList<Proveedor> lista = cliente.getProveedores();
        if (lista.isEmpty()) return "No hay proveedores registrados.";

        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DE ").append(cliente.getNombre()).append(":\n");

        double total = 0;
        for (Proveedor p : lista) {
            sb.append(" - ").append(p.getNombre()).append(" [").append(p.getTipoProveedor()).append("]");

            if (p.getContrato() != null && p.getContrato().estaActivo()) {
                sb.append(" | ACTIVO | ").append(formatearDinero(p.getContrato().getPrecio()));
                total += p.getContrato().getPrecio();
            } else {
                sb.append(" | CANCELADO/INACTIVO");
            }
            sb.append("\n");
        }
        sb.append(separador()).append("\nGasto Total Mensual: ").append(formatearDinero(total));
        return sb.toString();
    }

    public static boolean verificarTipo(ClienteEmpresa cliente, String tipo) {
        for (Proveedor p : cliente.getProveedores()) {
            if (p.getTipoProveedor().equalsIgnoreCase(tipo)) return true;
        }
        return false;
    }
}