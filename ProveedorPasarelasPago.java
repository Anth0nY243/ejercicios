package ejerGestorProveedores;

public class ProveedorPasarelasPago extends Proveedor {
    public ProveedorPasarelasPago(String nombre, String pais) throws GestionException {
        super(nombre, pais);
    }
    @Override
    public String getTipoProveedor() { return "Pasarela de Pago"; }
}