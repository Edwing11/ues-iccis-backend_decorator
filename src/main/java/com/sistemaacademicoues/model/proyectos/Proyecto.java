package com.sistemaacademicoues.model.proyectos;

/**
 *
 * @author edwin
 */
public interface Proyecto {

    String getDescripcion();

    double getCalificacion();

    void agregarEvaluacion(double nota);
}
