package ejerGestorProveedores;

public abstract class Proveedor {
    protected String nombre;
    protected String pais;
    protected Contrato contrato;

    public Proveedor(String nombre, String pais) throws GestionException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new GestionException("Error: El nombre del proveedor es obligatorio.");
        }
        if (pais == null || pais.trim().isEmpty()) {
            throw new GestionException("Error: El país es obligatorio.");
        }
        this.nombre = nombre;
        this.pais = pais;
    }

    public String getNombre() { return nombre; }
    public String getPais() { return pais; }
    public void asignarContrato(Contrato contrato) { this.contrato = contrato; }
    public Contrato getContrato() { return contrato; }
    public abstract String getTipoProveedor();
}