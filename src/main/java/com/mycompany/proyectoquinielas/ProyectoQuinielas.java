 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.proyectoquinielas;
import java.io.File;
/**
 *
 * @author USUARIO
 */
public class ProyectoQuinielas {
    public static void main(String[] args) {
         BDUsuarios bd = new BDUsuarios();
        File archivo = new File("usuarios.dat");
//        if(!archivo.exists())
            bd.darDeAlta("admin", "admin", "admin"); //consultar como hacerlo solo la primera vez
        bd.restaurar();
//        

        PantallaInicio pi = new PantallaInicio();
        pi.setVisible(true);
////        
        
//        Login l = new Login();
//        l.setVisible(true);
    }
}




