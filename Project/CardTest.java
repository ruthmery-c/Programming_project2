/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Project;

/**
 *
 * @author ruthmeryc
 */
public class CardTest {
    public static void main(String[] args){
        Card card1 = new Card("Charizard");
        Card card2 = new Card("Charmander", 30.2);
        Card card3 = new Card("Charmeleon",true);
        Card card4 = new Card("Bulbasaur",1.65,true,2);
        Card card5 = new Card("Ivysaur", true);
        Card card6 = new Card("Venasaur", true, 8);
        Card card7 = new Card("Eevee", 274.11,false,true,10);
        Card card8 = new Card();
        Card card9 = new Card(true);
        Card card10 = new Card( 74.99,true,false,0);
        System.out.println(card1);
        System.out.println(card2);
        System.out.println(card3);
        System.out.println(card4);
        System.out.println(card5);
        System.out.println(card6);
        System.out.println(card7);
        System.out.println(card8);
        System.out.println(card9);
        System.out.println(card10);
    }
}
