/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Ventana de inicio de sesion que valida credenciales y asigna roles de seguridad.
 */

package com.ldan_dev.proyectofinalpoo;

import com.ldan_dev.proyectofinalpoo.ExcelOperadorUtil;
import com.ldan_dev.proyectofinalpoo.SistemaTransporteUI3;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;

public class LoginUi
extends JFrame {
    private JButton btnLogin;
    private JLabel lblPassword;
    private JLabel lblUsuario;
    private JPasswordField txtPassword;
    private JTextField txtUsuario;

    public LoginUi() {
        this.initComponents();
        this.setLocationRelativeTo(null);
    }

    private void initComponents() {
        this.txtUsuario = new JTextField();
        this.txtPassword = new JPasswordField();
        this.btnLogin = new JButton();
        this.lblUsuario = new JLabel();
        this.lblPassword = new JLabel();
        this.setDefaultCloseOperation(3);
        this.setTitle("Login Sistema Transporte");
        this.lblUsuario.setText("Usuario");
        this.lblPassword.setText("Contrase\u00f1a");
        this.btnLogin.setText("Iniciar Sesion");
        this.btnLogin.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent evt) {
                LoginUi.this.btnLoginActionPerformed(evt);
            }
        });
        GroupLayout layout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(60, 60, 60).addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.lblUsuario).addComponent(this.lblPassword).addComponent(this.txtUsuario, -2, 220, -2).addComponent(this.txtPassword, -2, 220, -2).addComponent(this.btnLogin, -2, 220, -2)).addContainerGap(60, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(40, 40, 40).addComponent(this.lblUsuario).addGap(5, 5, 5).addComponent(this.txtUsuario, -2, 35, -2).addGap(20, 20, 20).addComponent(this.lblPassword).addGap(5, 5, 5).addComponent(this.txtPassword, -2, 35, -2).addGap(30, 30, 30).addComponent(this.btnLogin, -2, 40, -2).addContainerGap(40, Short.MAX_VALUE)));
        this.pack();
    }

    private void btnLoginActionPerformed(ActionEvent evt) {
        String usuario = this.txtUsuario.getText().trim();
        String login = new String(this.txtPassword.getPassword());
        boolean acceso = false;
        String rol = "OPERADOR";
        try {
            acceso = ExcelOperadorUtil.validarLogin(usuario, login);
            if (acceso) {
                rol = ExcelOperadorUtil.obtenerRol(usuario, login);
            }
        }
        catch (Exception e) {
            System.out.println("Validando por credenciales de contingencia...");
        }
        // Credencial de contingencia admin — password debe coincidir con ExcelOperadorUtil
        if (!acceso && usuario.equals("admin") && login.equals("12345")) {
            acceso = true;
            rol = "ADMIN";
        }
        if (acceso) {
            JOptionPane.showMessageDialog(this, "Bienvenido al sistema  [Rol: " + rol + "]");
            try {
                SistemaTransporteUI3 menu = new SistemaTransporteUI3(rol);
                menu.setVisible(true);
                this.dispose();
            }
            catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error al abrir el sistema");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contrase\u00f1a incorrectos");
            this.txtPassword.setText("");
            this.txtPassword.requestFocus();
        }
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if (!"Nimbus".equals(info.getName())) continue;
                UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        EventQueue.invokeLater(new Runnable(){

            @Override
            public void run() {
                new LoginUi().setVisible(true);
            }
        });
    }
}

