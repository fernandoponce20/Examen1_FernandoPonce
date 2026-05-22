/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fernandoponce_examen1;

import java.util.Scanner;

/**
 *
 * @author Fernando Ponce
 */
public class FernandoPonce_Examen1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int password = 1234;
        int contrasena;
        int vidas = 4;
        
        System.out.println("Ingrese una contrasena");
        contrasena = leer.nextInt();
        
        while (vidas > 0){
        if (contrasena < password) {
            System.out.println("La contrasena es menor ");
            else if(contrasena > password);
            System.out.println("Lacontraseña es mayor");
            else;
            System.out.println("La contraseña es correcta");
                
        
        
        
                
        }           
    }
  }
}
