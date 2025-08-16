/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gasolina;

import java.util.Scanner;

/**
 *
 * @author mayqm
 */
public class GASOLINA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int clave;
        double litros, precio = 0, total;

        System.out.print("Ingrese la clave de gasolina (1,2,3...): ");
        clave = sc.nextInt();

        System.out.print("Ingrese litros consumidos: ");
        litros = sc.nextDouble();

        switch (clave) {
            case 1: precio = 30.00; break;
            case 2: precio = 32.50; break;
            case 3: precio = 35.00; break;
            default: System.out.println("Clave inválida"); return;
        }

        total = litros * precio;
        System.out.println("El importe total es: Q" + total);
    }
}

    
    

