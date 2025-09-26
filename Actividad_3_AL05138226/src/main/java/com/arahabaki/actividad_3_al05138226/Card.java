/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.arahabaki.actividad_3_al05138226;

/**
 *
 * @author Lisaa
 */
public class Card {
    int number;
    String figure;
    
    String[] figuresArray = {"Treboles", "Corazones", "Picas", "Diamantes"};
    
    public Card(int pnumber, String pfigure){
        number = pnumber;
        figure = pfigure;
    }
    public String toString(){
        return "Numero: " + number + "Palo: " + figure;
    }
}
