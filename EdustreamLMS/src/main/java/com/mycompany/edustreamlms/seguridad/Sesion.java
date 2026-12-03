
package com.mycompany.edustreamlms.seguridad;

import com.edustream.edustream.Usuario;

public class Sesion {

    private static Usuario Usuario_que_logueamos;

    // Guarda el usuario que inicio sesion
    public void iniciarSesion(Usuario usuario) {

        Usuario_que_logueamos = usuario;

        System.out.println("Sesion iniciada correctamente.");
    }

    // Obtiene el usuario que tiene la sesion iniciada
    public Usuario getUsuario_que_logueamos() {

        return Usuario_que_logueamos;
    }

    // Comprueba si existe una sesion activa
    public boolean sesionActiva() {

        return Usuario_que_logueamos != null;
    }

    // Cierra la sesion del usuario
    public void cerrarSesion() {

        Usuario_que_logueamos = null;

        System.out.println("Sesion cerrada correctamente.");
    }
}
