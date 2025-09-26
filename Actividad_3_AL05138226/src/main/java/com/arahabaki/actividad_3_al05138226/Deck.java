/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.arahabaki.actividad_3_al05138226;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
/**
 *
 * @author Lisaa
 */
public class Deck {
    static ArrayList <Card> clickCard = new ArrayList<Card>();
    
    public void Deck(){
        createDeck();
    }
    
    public void createDeck(){
        int i;
        System.out.println("Se ha creado la baraja de poker");
        
        for (i = 0; i < 13; ++i){
            clickCard.add(new Card(i+1, "Treboles"));
            clickCard.add(new Card(i+1, "Corazones"));
            clickCard.add(new Card(i+1, "Picas"));
            clickCard.add(new Card(i+1, "Diamantes"));
        }
    }
    
    public void shuffleDeck(){
        System.out.print("\n Se mezcló la baraja");
        Collections.shuffle(clickCard);
    }
    
    public void showDeck(){
        for(Card iCard: clickCard){
            System.out.println(iCard.toString());
        }
    }
    
    public void headDeck(){
        if(!clickCard.isEmpty()){
            System.out.println(clickCard.get(0).toString());
            Card carta = clickCard.remove(0);
            System.out.println("Quedan " + clickCard.size()+ "cartas.");
        }
        else{
        System.out.println("No hay cartas en la baraja.");
        }
    }
    
    public void pickDeck(){
        if (!clickCard.isEmpty()) {
            Random rand =new Random();
            System.out.println(clickCard.get(rand.nextInt(clickCard.size())).toString());
            Card carta = clickCard.remove(0);
            System.out.println("Quedan " + clickCard.size()+ "cartas.");
        } 
        else {
            System.out.println("No hay cartas en la baraja.");
        }

    }
    
    public void handDeck(){
        if(clickCard.size()>= 5){
            System.out.println("Mano de 5 cartas: ");
            for (int i =0; i < 5; i++){
                System.out.println(clickCard.get(i));
                System.out.println("Quedan " + clickCard.size()+ "cartas.");
                Card carta = clickCard.remove(0);
            }
        }
        else{
            System.out.println("No hay suficientes cartas en la baraja.");
        }
    }
}

