package ejerGestorProveedores;

public class Contrato {
    private double precio;
    private int duracionMeses;
    private boolean activo;

    public Contrato(double precio, int duracionMeses) throws GestionException {
        if (precio < 0) {
            throw new GestionException("Error: El precio no puede ser negativo.");
        }
        if (duracionMeses <= 0) {
            throw new GestionException("Error: La duración debe ser mayor a 0 meses.");
        }
        this.precio = precio;
        this.duracionMeses = duracionMeses;
        this.activo = true;
    }

    public double getPrecio() { return precio; }
    public int getDuracionMeses() { return duracionMeses; }
    public boolean estaActivo() { return activo; }
    public void cancelar() { this.activo = false; }
}