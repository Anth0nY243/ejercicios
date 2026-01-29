package ejerGestorProveedores;

public class ProveedorCloud extends Proveedor {
    public ProveedorCloud(String nombre, String pais) throws GestionException {
        super(nombre, pais);
    }
    @Override
    public String getTipoProveedor() { return "Cloud"; }
}