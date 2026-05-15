package com.sistemaacademicoues.model.proyectos;

/**
 *
 * @author edwin
 */
public class ProyectoImpactado extends ProyectoDecorator {

    public ProyectoImpactado(Proyecto proyecto) {
        super(proyecto);
    }

    @Override
    public String getDescripcion() {

        return proyecto.getDescripcion()  + " | Proyecto con impacto científico";
    }

    @Override
    public double getCalificacion() {

        double base = proyecto.getCalificacion();
        return base + 5;
    }
}
