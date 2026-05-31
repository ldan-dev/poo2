/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase abstracta o entidad base para herencia de usuarios del sistema.
 */

package com.ldan_dev.proyectofinalpoo;

public class UsuarioSistema {
    private String usuario;
    private String password;
    private String rol;

    public UsuarioSistema(String usuario, String password, String rol) {
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
    }

    public String getUsuario() {
        return this.usuario;
    }

    public String getPassword() {
        return this.password;
    }

    public String getRol() {
        return this.rol;
    }

    public boolean validarAcceso(String user, String pass) {
        return this.usuario.equals(user) && this.password.equals(pass);
    }
}

