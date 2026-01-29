package ejerGestorProveedores;
import java.util.ArrayList;

public class ClienteEmpresa {
    private String nombre;
    private ArrayList<Proveedor> proveedoresContratados;

    public ClienteEmpresa(String nombre) throws GestionException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new GestionException("Error: El nombre de la empresa no puede estar vacío.");
        }
        this.nombre = nombre;
        this.proveedoresContratados = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public void agregarProveedor(Proveedor proveedor) { this.proveedoresContratados.add(proveedor); }
    public ArrayList<Proveedor> getProveedores() { return proveedoresContratados; }
}