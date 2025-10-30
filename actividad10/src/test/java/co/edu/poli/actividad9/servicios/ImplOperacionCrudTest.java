package co.edu.poli.actividad9.servicios;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import co.edu.poli.actividad9.model.Comentario;
import co.edu.poli.actividad9.model.Ingrediente;
import co.edu.poli.actividad9.model.Instruction;
import co.edu.poli.actividad9.model.Pais;
import co.edu.poli.actividad9.model.Receta;
import co.edu.poli.actividad9.model.ValorNutricional;

public class ImplOperacionCrudTest {
    private ImplOperacionCrud crud;


    @AfterEach
    public void tearDown() {
        try {
            java.nio.file.Files.deleteIfExists(java.nio.file.Paths.get("recetas.bin"));
        } catch (java.io.IOException ignored) {
        }
    }

    @Test
    @DisplayName("CRUD básico + serializar/deserializar debe funcionar")
    void testCreateReadUpdateDeleteAndSerialize() {
        Ingrediente[] ingredientes = { new Ingrediente("A", "g", 100.0) };
        Instruction[] instrucciones = { new Instruction("I1", 1, "desc", 5, "F") };
        ValorNutricional valor = new ValorNutricional(100, 1,1,1);
        Comentario comentario = new Comentario("C1","U",4.0);
        Pais pais = new Pais("CO","Colombia");

        Receta r = new Receta("Media", ingredientes, "Autor", instrucciones, 10, 20, "Horno", "Tipo", 2, "Cat", "Desc", valor, 1, pais, 2025, false, comentario, 4.0);

        assertAll("CRUD",
                () -> assertTrue(crud.create(r), "create should return true"),
                () -> {
                    Receta read = crud.read(1);
                    assertNotNull(read);
                    assertEquals("Desc", read.getDescripcion());
                },
                () -> {
                    Receta read = crud.read(1);
                    read.setPorciones(5);
                    assertTrue(crud.update(read));
                    assertEquals(5, crud.read(1).getPorciones());
                },
                () -> {
                    assertTrue(crud.delete(1));
                    assertNull(crud.read(1));
                }
        );

        assertTrue(crud.create(r));
        assertTrue(crud.serializar());

        ImplOperacionCrud other = new ImplOperacionCrud(2);
        assertTrue(other.deserializar());
        Receta[] todas = other.readAll();
        assertTrue(todas.length >= 1);
        boolean found = false;
        for (Receta x: todas) if (x != null && x.getIdReceta() == 1) found = true;
        assertTrue(found, "Deserialized array should contain the recipe with id 1");
    }
}
