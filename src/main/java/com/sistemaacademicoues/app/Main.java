package com.sistemaacademicoues.app;
/**
 *
 * @author edwin
 */


import com.sistemaacademicoues.model.personas.Estudiante;
import com.sistemaacademicoues.model.personas.Profesor;
import com.sistemaacademicoues.model.academico.Curso;
import com.sistemaacademicoues.model.proyectos.Proyecto;
import com.sistemaacademicoues.model.proyectos.ProyectoBase;
import com.sistemaacademicoues.model.proyectos.ProyectoImpactado;

public class Main {

    public static void main(String[] args) {

        Profesor profesor =  new Profesor("Carlos Perez", "Colombia");

        Proyecto proyecto = new ProyectoBase("Investigacion Amazonica");

        proyecto.agregarEvaluacion(80);
        proyecto.agregarEvaluacion(60);
        proyecto.agregarEvaluacion(90);

        proyecto = new ProyectoImpactado(proyecto);

        profesor.asignarProyecto(proyecto);

        Curso curso = new Curso("Ingeniería de Software", profesor, proyecto);

        Estudiante e1 =  new Estudiante("Ana", "Peru");

        Estudiante e2 =  new Estudiante("Luis", "Brasil");

        curso.agregarEstudiante(e1);
        curso.agregarEstudiante(e2);

        curso.mostrarInfo();
    }
}
