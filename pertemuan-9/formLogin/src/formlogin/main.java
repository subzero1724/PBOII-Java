/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package formlogin;

/**
 *
 * @author rapuri
 */


import Database.Konektor;
import java.sql.Connection;
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Connection conn = Konektor.getConnection();
       if (conn != null){
           System.out.println("Berhasil");
       }
    }
    
}
