package com.sistemaacademicoues.service;

/**
 *
 * @author edwin
 */
import com.sistemaacademicoues.model.proyectos.ProyectoBase;

public class ProyectoService {

    public void validarEstadoProyecto(
            ProyectoBase proyecto) {

        if(proyecto.proyectoCerrado()) {

            System.out.println(
                    "El proyecto ha sido cerrado");
        } else {

            System.out.println(
                    "El proyecto sigue activo");
        }
    }
}
