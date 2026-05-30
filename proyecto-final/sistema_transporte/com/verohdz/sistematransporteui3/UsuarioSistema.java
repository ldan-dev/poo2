/*
 * Decompiled with CFR 0.152.
 */
package com.verohdz.sistematransporteui3;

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

