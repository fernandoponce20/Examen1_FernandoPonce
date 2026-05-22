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
        int password = 123;
        int contrasena;
        int vidas = 4;

        while (vidas > 0) {
            System.out.print("Ingrese una contrasena: ");
            contrasena = leer.nextInt();
            if (contrasena < password) {
                System.out.println("La contrasena es mayor a tu contrasena");
            } else if (contrasena > password) {
                System.out.println("Lacontrasena es menor a tu contrasena");
            } else {
                System.out.println("La contrasena es correcta");
                break;
            }
            vidas--;
            System.out.print("Vidas: ");
            System.out.println(vidas);

                
                  
    }
  }
}
