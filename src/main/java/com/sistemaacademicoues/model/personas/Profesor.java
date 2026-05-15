/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sistemaacademicoues.model.personas;

/**
 *
 * @author edwin
 */
import com.sistemaacademicoues.model.proyectos.Proyecto;

public class Profesor extends Persona {

    private Proyecto proyecto;

    public Profesor(String nombre, String pais) {
        super(nombre, pais);
    }

    public void asignarProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }
}
