package ejerGestorProveedores;

public class ProveedorSaaS extends Proveedor {
    public ProveedorSaaS(String nombre, String pais) throws GestionException {
        super(nombre, pais);
    }
    @Override
    public String getTipoProveedor() { return "SaaS"; }
}