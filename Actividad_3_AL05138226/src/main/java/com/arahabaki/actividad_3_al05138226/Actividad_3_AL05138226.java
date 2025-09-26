/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.arahabaki.actividad_3_al05138226;

import java.util.Scanner;
/**
 *
 * @author Lisaa
 */
public class Actividad_3_AL05138226 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deck objDeck = new Deck();
        objDeck.createDeck();
        int option;
        do{
            System.out.print("\nEscoja una opción del menú: \n");
            System.out.print("""
                             1. Mezclar
                             2. Mostrar primera carta
                             3. Escoger
                             4. Mano \n""");
        
        option = scanner.nextInt();
        
            switch (option){
                case 1:
                    objDeck.shuffleDeck();
                    break;
                case 2:
                    objDeck.headDeck();
                    break;
                case 3:
                    objDeck.pickDeck();
                    break;
                case 4:
                    objDeck.handDeck();
                    break; 
                default:
                    System.out.print("Por favor, seleccione una opción.");
                break;
            }
        }

        while(option!=0);
        
        scanner.close();
    }
    
}
