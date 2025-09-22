/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica_parcial3;

/**
 *
 * @author User
 */
import java.util.Scanner;
public class Main {

    //ESTO ES EL EJERCICIO DE CLASE DE MCPATO Y SUS SOBRINOS PERO M[AS COMPLICADO
    //NOMAS PORQUE ME GUSTA EL SUFRIMIENTO INTELECTUAL DE NO SABER QUE HACER LOL
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        String[] nombres = {"Hugo","Paco","Luis"};
        String[] dias = {"Sabado", "Domingo"};
        int[][] pisto_hueviado = new int[3][2];
        int suma = 0;
        int total = 0;
        
        
        for(int i = 0; i < pisto_hueviado.length;i++) {
            
            System.out.println("Ingresar la cantidad tomada por  "+ nombres[i]);
            for(int j = 0 ; j < pisto_hueviado[i].length; j++) {
                
                System.out.println("Ingrese lo que tomo el dia  "+dias[j]);
                pisto_hueviado[i][j] = scanner.nextInt();
                
                suma += pisto_hueviado[i][j];
            }
              
            total += suma;
            
            
        } System.out.println("Este es el total de dinero tomado por los chicos");
            System.out.println(suma);
            
        
        
        
    }
    
     
    
    
}
