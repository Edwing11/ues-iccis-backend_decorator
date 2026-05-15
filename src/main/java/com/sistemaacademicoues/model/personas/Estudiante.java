package com.sistemaacademicoues.model.personas;

/**
 *
 * @author edwin
 */
import java.util.ArrayList;
import java.util.List;
import com.sistemaacademicoues.model.academico.Curso;

public class Estudiante extends Persona {

    private List<Curso> cursos = new ArrayList<>();

    public Estudiante(String nombre, String pais) {
        super(nombre, pais);
    }

    public void agregarCurso(Curso curso) {
        cursos.add(curso);
    }

    public List<Curso> getCursos() {
        return cursos;
    }
}
