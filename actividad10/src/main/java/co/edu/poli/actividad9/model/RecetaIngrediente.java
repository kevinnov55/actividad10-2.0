package co.edu.poli.actividad9.model;

/**
 * Representa un ingrediente utilizado en las recetas de cocina.
 * Contiene información sobre el nombre, cantidad y unidad de medida.
 * 
 * @author Kevin Ovalle
 * @version 1.1
 * @since 2025-10-23
 */
public class RecetaIngrediente {
    
    /** Nombre del ingrediente */
    private String nombre;

    /** Cantidad necesaria del ingrediente */
    private double cantidad;

    /** Unidad de medida (gramos, litros, cucharadas, etc.) */
    private String unidad; 

    /**
     * Constructor para crear un ingrediente con sus características.
     * 
     * @param nombre Nombre del ingrediente
     * @param unidad Unidad de medida
     * @param cantidad Cantidad necesaria
     */
    public RecetaIngrediente(String nombre, String unidad, double cantidad) {
        this.nombre = nombre;
        this.unidad = unidad;
        this.cantidad = cantidad;
    }
    /**
     * Obtiene el nombre del ingrediente.
     * 
     * @return nombre del ingrediente
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre del ingrediente.
     * 
     * @param nombre nuevo nombre del ingrediente
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la cantidad del ingrediente.
     * 
     * @return cantidad necesaria
     */
    public double getCantidad() {
        return cantidad;
    }

    /**
     * Establece la cantidad del ingrediente.
     * 
     * @param cantidad nueva cantidad
     */
    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Obtiene la unidad de medida del ingrediente.
     * 
     * @return unidad de medida
     */
    public String getUnidad() {
        return unidad;
    }

    /**
     * Establece la unidad de medida del ingrediente.
     * 
     * @param unidad nueva unidad de medida
     */
    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }
    /**
     * Retorna una representación en cadena del ingrediente.
     * 
     * @return texto con nombre, cantidad y unidad del ingrediente
     */
    @Override
    public String toString() {
        return String.format("Ingrediente: %s (%.2f %s)", nombre, cantidad, unidad);
    }
}
