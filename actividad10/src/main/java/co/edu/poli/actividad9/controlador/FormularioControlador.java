package co.edu.poli.actividad9.controlador;

import co.edu.poli.actividad9.model.Comentario;
import co.edu.poli.actividad9.model.Ingrediente;
import co.edu.poli.actividad9.model.Instruction;
import co.edu.poli.actividad9.model.Pais;
import co.edu.poli.actividad9.model.Receta;
import co.edu.poli.actividad9.model.ValorNutricional;
import co.edu.poli.actividad9.servicios.ImplOperacionCrud;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Controlador que enlaza la vista JavaFX con las operaciones CRUD de recetas.
 *
 * <p>Se adapta al modelo del paquete actividad9, con las clases Receta, RecetaPostre,
 * RecetaEspecial, Comentario, etc. Delegando la persistencia a la clase
 * {@link ImplOperacionCrud}.</p>
 *
 * @author Kevin
 */
public class FormularioControlador {

    private final ImplOperacionCrud crud;
    private final ObservableList<Receta> listaRecetas;

    /** Constructor: inicializa el CRUD y la lista observable usada en la vista */
    public FormularioControlador() {
        crud = new ImplOperacionCrud();
        listaRecetas = FXCollections.observableArrayList();
    }
    /**
     * Crea una receta con los datos básicos proporcionados.
     *
     * @param id ID de la receta
     * @param descripcion Descripción de la receta
     * @param porciones Número de porciones
     * @param calificacion Calificación (0.0 - 5.0)
     * @param anioCreacion Año de creación
     * @param autor Nombre del chef o autor
     * @return Mensaje con el resultado de la operación
     */
    public String crearReceta(int id, String descripcion, int porciones, double calificacion, int anioCreacion, String autor) {
        try {
            Pais pais = new Pais("CO", "Colombia");
            Ingrediente[] ingredientes = { new Ingrediente("Ingrediente principal", "g", 100.0) };
            Instruction[] instrucciones = { new Instruction("INS01", 1, "Preparar receta básica", 15, "Media") };
            ValorNutricional valor = new ValorNutricional(200, 10, 5, 25);
            Comentario comentario = new Comentario("C001", autor, "2025-10-30", calificacion);

            Receta nueva = new Receta(
                    "Media", ingredientes, autor, instrucciones, 15, 20, "Horno",
                    "Plato Principal", porciones, "General", descripcion,
                    valor, id, pais, anioCreacion, false, comentario, calificacion
            );

            if (crud.create(nueva)) {
                listaRecetas.add(nueva);
                return "Receta creada correctamente.";
            }
            return "No se pudo crear la receta (duplicada o límite alcanzado).";
        } catch (Exception e) {
            return "Error al crear receta: " + e.getMessage();
        }
    }

    /** Busca una receta por ID */
    public Receta leerReceta(int id) {
        return crud.read(id);
    }

    /** Devuelve todas las recetas registradas */
    public ObservableList<Receta> listarRecetas() {
        listaRecetas.clear();
        Receta[] todas = crud.readAll();
        for (Receta r : todas) {
            if (r != null) listaRecetas.add(r);
        }
        return listaRecetas;
    }

    /** Actualiza una receta existente */
    public String actualizarReceta(int id, int nuevasPorciones, double nuevaCalificacion) {
        Receta receta = crud.read(id);
        if (receta != null) {
            receta.setPorciones(nuevasPorciones);
            receta.setCalificacion(nuevaCalificacion);
            if (crud.update(receta))
                return "Receta actualizada correctamente.";
            else
                return "Error al actualizar la receta.";
        }
        return "No se encontró receta con ese ID.";
    }

    /** Elimina una receta por su ID */
    public String eliminarReceta(int id) {
        return crud.delete(id) ? "Receta eliminada." : "No existe receta con ese ID.";
    }

    /** Serializa las recetas a archivo */
    public String serializar() {
        return crud.serializar() ? "Recetas guardadas correctamente." : "Error al serializar.";
    }

    /** Deserializa las recetas desde archivo */
    public String deserializar() {
        boolean ok = crud.deserializar();
        if (ok) {
            listarRecetas();
            return "Recetas cargadas correctamente.";
        }
        return "Error al deserializar.";
    }
}
