package com.sistemaacademicoues.model.proyectos;

/**
 *
 * @author edwin
 */
import java.util.ArrayList;
import java.util.List;

public class ProyectoBase implements Proyecto {

    private String descripcion;

    private List<Double> evaluaciones =
            new ArrayList<>();

    public ProyectoBase(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public void agregarEvaluacion(double nota) {
        evaluaciones.add(nota);
    }

    @Override
    public double getCalificacion() {

        if(evaluaciones.isEmpty()) {
            return 0;
        }

        double suma = 0;

        for(double n : evaluaciones) {
            suma += n;
        }

        return suma / evaluaciones.size();
    }

    public boolean proyectoCerrado() {

        int malas = 0;

        for(double n : evaluaciones) {

            if(n < 70) {
                malas++;
            }
        }

        return malas >= evaluaciones.size() / 2;
    }
}
