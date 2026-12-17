/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Estremote
 */
public class ConectaBanco {
    
    // As credenciais vêm de variáveis de ambiente para não ficarem expostas no código.
    // Configure DB_USUARIO e DB_SENHA no seu computador (ou no NetBeans, em Run > Environment).
    private static String caminho = "jdbc:postgresql://localhost:5432/";
    private static String usuario = System.getenv().getOrDefault("DB_USUARIO", "postgres");
    private static String banco = "projeto_final";
    private static String senha = System.getenv().getOrDefault("DB_SENHA", "");
    public static Connection con = null;
    
    public static void conectaPostgreSQL(){
        
        try {
            Class.forName("org.postgresql.Driver");
            try{
                con = DriverManager.getConnection(caminho+banco, 
                        usuario, senha);
            }catch(SQLException e){
                System.out.println("Caminho, usuário ou senha incorreta");
                System.out.println("Erro: "+e);
            }
        } catch (ClassNotFoundException ex) {
            System.out.println("Classe não Encontrada!!!" + ex);
        }
    }
}
