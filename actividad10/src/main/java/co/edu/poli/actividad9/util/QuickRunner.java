package co.edu.poli.actividad9.util;

import co.edu.poli.actividad9.model.*;
import co.edu.poli.actividad9.servicios.ImplOperacionCrud;

/**
 * Small runner to exercise ImplOperacionCrud create + serialize + deserialize programmatically.
 */
public class QuickRunner {
    public static void main(String[] args) {
        ImplOperacionCrud crud = new ImplOperacionCrud(5);
        System.out.println("Creando receta de prueba...");
        Ingrediente[] ingredientes = { new Ingrediente("Ingrediente principal", "g", 100.0) };
        Instruction[] instrucciones = { new Instruction("INS01", 1, "Preparar receta básica", 15, "Media") };
        ValorNutricional valor = new ValorNutricional(200, 10, 5, 25);
        Comentario comentario = new Comentario("C001", "Chef Test", 4.5);
        Pais pais = new Pais("CO","Colombia");

        Receta nueva = new Receta("Media", ingredientes, "Chef Test", instrucciones, 15, 20, "Horno", "Plato Principal",
                2, "General", "Receta prueba", valor, 1, pais, 2025, false, comentario, 4.5);

        System.out.println("create: " + crud.create(nueva));
        System.out.println("serializar: " + crud.serializar());

        ImplOperacionCrud otro = new ImplOperacionCrud(2);
        System.out.println("deserializar en otro: " + otro.deserializar());
        Receta[] todas = otro.readAll();
        System.out.println("Total deserializadas: " + todas.length);
        for (Receta r : todas) if (r != null) System.out.println(" - ID=" + r.getIdReceta() + " desc=" + r.getDescripcion());
    }
}
