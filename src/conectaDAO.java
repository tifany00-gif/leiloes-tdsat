
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */
public class conectaDAO {
    
    public Connection connectDB(){
        Connection conn = null;
        
        String usuario = "root";
        String senha = "";
        
        // Lê usuário e senha do arquivo local db.properties (não vai para o GitHub)
        java.util.Properties config = new java.util.Properties();
        try (java.io.FileInputStream arquivo = new java.io.FileInputStream("db.properties")) {
            config.load(arquivo);
            usuario = config.getProperty("user", "root");
            senha = config.getProperty("password", "");
        } catch (java.io.IOException erro) {
            // sem arquivo: usa o usuário root sem senha
        }
        
        try {
        
            conn = DriverManager.getConnection("jdbc:mysql://localhost/uc11", usuario, senha);
            
        } catch (SQLException erro){
            JOptionPane.showMessageDialog(null, "Erro ConectaDAO" + erro.getMessage());
        }
        return conn;
    }
    
}
