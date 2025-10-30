package co.edu.poli.actividad9.model;

/**
 * Representa un paso dentro de una receta de cocina.
 * Cada paso contiene un número, una descripción,
 * un tipo de acción a realizar y la duración estimada.
 * 
 * Ejemplo: Paso 1 - "Cortar las verduras" (5 min).
 * 
 * @author Kevin Ovalle
 * @version 1.0
 * @since 2025-10-23
 */
public class Paso {
    /** Número del paso dentro de la receta */
    private final int numero;
    /** Descripción de la acción a realizar */
    private final String descripcion;
    /** Tipo de acción (ejemplo: cortar, mezclar, hornear) */
    private final String tipoDeAccion;
    /** Duración estimada en minutos */
    private int duracion; 

    /**
     * Constructor completo que inicializa todos los atributos de un paso.
     * 
     * @param numero Número del paso en la receta
     * @param descripcion Descripción detallada de la acción
     * @param tipoDeAccion Tipo de acción a realizar
     * @param duracion Duración estimada en minutos
     */
    public Paso(int numero, String descripcion, String tipoDeAccion, int duracion) {
        this.numero = numero;
        this.descripcion = descripcion;
        this.tipoDeAccion = tipoDeAccion;
        this.duracion = duracion;
    }

    /**
     * Constructor alternativo que permite crear un paso sin indicar la duración.
     * 
     * @param numero Número del paso en la receta
     * @param descripcion Descripción detallada de la acción
     * @param tipoDeAccion Tipo de acción a realizar
     */
    public Paso(int numero, String descripcion, String tipoDeAccion) {
        this.numero = numero;
        this.descripcion = descripcion;
        this.tipoDeAccion = tipoDeAccion;
        this.duracion = 0; // Duración por defecto
    }

    /**
     * Obtiene el número del paso.
     * 
     * @return Número del paso
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Obtiene la descripción del paso.
     * 
     * @return Descripción del paso
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Obtiene el tipo de acción del paso.
     * 
     * @return Tipo de acción
     */
    public String getTipoDeAccion() {
        return tipoDeAccion;
    }

    /**
     * Obtiene la duración del paso.
     * 
     * @return Duración en minutos
     */
    public int getDuracion() {
        return duracion;
    }

    /**
     * Establece la duración del paso.
     * 
     * @param duracion Nueva duración en minutos
     */
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    /**
     * Retorna una representación en texto del paso.
     * 
     * @return Cadena con el número, tipo de acción, descripción y duración
     */
    @Override
    public String toString() {
        return "Paso " + numero + ": " + tipoDeAccion + " - " + descripcion + " (" + duracion + " min)";
    }
}