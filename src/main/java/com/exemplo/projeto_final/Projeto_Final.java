/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.exemplo.projeto_final;

import conexao.ConectaBanco;
import javax.swing.JOptionPane;
import view.Login;
import view.TelaPrincipal;
/**
 *
 * @author Estremote
 */
public class Projeto_Final {


    public static void main(String[] args) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            System.out.println("Erro ao mudar o visual: " + ex);
        }

        ConectaBanco.conectaPostgreSQL();

        // se não conectou, avisa e fecha
        if (ConectaBanco.con == null) {
            JOptionPane.showMessageDialog(null, "Não foi possível conectar ao banco de dados!\n"
                    + "Verifique se o PostgreSQL está ligado e se o banco projeto_final existe.",
                    "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }

        // primeiro abre o login
        Login login = new Login(null, true);
        login.setVisible(true);

        // se o login deu certo abre a tela principal
        if (Login.usuarioLogado != null) {
            TelaPrincipal tp = new TelaPrincipal();
            tp.setVisible(true);
        } else {
            System.exit(0);
        }
    }
}
