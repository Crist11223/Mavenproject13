/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject13;

/**
 *
 * @author user
 */
import java.util.Scanner;
public class Mavenproject13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        int[][] asientos  = new int [3][4];
        System.out.println (" Ingrese fila (0 a 2)");
       int fila=sc.nextInt();
            System.out.println(" Ingrese columna (0 a 3)");
       int columna=sc.nextInt();
            asientos[fila][columna]=1;
       System.out.println("Estamos en la sala:");
       for (int i =0; i<3; i++){
       for (int j=0;j<4;j++){
       System.out.print(asientos[i][j]+"");
       }
       System.out.println();
    }
       sc.close();
    }
}
       