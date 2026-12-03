
package com.mycompany.edustreamlms.seguridad;

import com.edustream.edustream.Profesor;
import com.edustream.edustream.Estudiante;
import com.edustream.edustream.Usuario;

public class Seguridad {

    // Verifica si ya existe una sesion activa
    public boolean verificarSesion(Sesion sesion) {

        if (sesion == null || !sesion.sesionActiva()) {

            System.out.println("Debes de iniciar sesion.");

            return false;
        }

        return true;
    }

    // Verifica si es profesor el usuario
    public boolean permitirProfesor(Sesion sesion) {

        if (!verificarSesion(sesion)) {

            return false;
        }

        if (sesion.getUsuario_que_logueamos() instanceof Profesor) {

            return true;
        }

        return false;
    }

    // Verifica si el usuario es estudiante
    public boolean permitirEstudiante(Sesion sesion) {

        if (!verificarSesion(sesion)) {

            return false;
        }

        if (sesion.getUsuario_que_logueamos() instanceof Estudiante) {

            return true;
        }

        return false;
    }

    // Verifica que el ussuario es el mismo
    public boolean verificarUsuario(Sesion sesion, Usuario usuario) {

        return verificarSesion(sesion)
                && usuario != null
                && sesion.getUsuario_que_logueamos() == usuario
                && (permitirProfesor(sesion) || permitirEstudiante(sesion));
    }

    // Verifica si el curso  pertenezca al profesor
    public boolean permitirCursoProfesor(Sesion sesion, int idProfesor) {

        return permitirProfesor(sesion)
                && sesion.getUsuario_que_logueamos().getId() == idProfesor;
    }

    // Verifica que el estudiante realice por si mismo la matricula
    public boolean permitirMatricula(Sesion sesion, int idEstudiante) {

        return permitirEstudiante(sesion)
                && sesion.getUsuario_que_logueamos().getId() == idEstudiante;
    }
}
