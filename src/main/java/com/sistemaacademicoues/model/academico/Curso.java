package com.sistemaacademicoues.model.academico;

/**
 *
 * @author edwin
 */
import java.util.ArrayList;
import java.util.List;

import com.sistemaacademicoues.model.personas.Estudiante;
import com.sistemaacademicoues.model.personas.Profesor;
import com.sistemaacademicoues.model.proyectos.Proyecto;

public class Curso {

    private String nombre;
    private Profesor profesor;
    private Proyecto proyecto;

    private List<Estudiante> estudiantes =
            new ArrayList<>();

    public Curso(String nombre,
                 Profesor profesor,
                 Proyecto proyecto) {

        this.nombre = nombre;
        this.profesor = profesor;
        this.proyecto = proyecto;
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void mostrarInfo() {

        System.out.println("Curso: " + nombre);

        System.out.println("Profesor: "  + profesor.getNombre());

        System.out.println("Proyecto: "  + proyecto.getDescripcion());

        System.out.println("Calificación: " + proyecto.getCalificacion());

        System.out.println("Estudiantes:");

        for(Estudiante e : estudiantes) {
            System.out.println("- "
                    + e.getNombre()
                    + " | País: "
                    + e.getPais());
        }
    }
}
