package com.sistemaacademicoues.model.proyectos;

/**
 *
 * @author edwin
 */
public abstract class ProyectoDecorator implements Proyecto {

    protected Proyecto proyecto;

    public ProyectoDecorator(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    @Override
    public String getDescripcion() {
        return proyecto.getDescripcion();
    }

    @Override
    public double getCalificacion() {
        return proyecto.getCalificacion();
    }

    @Override
    public void agregarEvaluacion(double nota) {
        proyecto.agregarEvaluacion(nota);
    }
}