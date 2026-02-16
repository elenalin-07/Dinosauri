/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dinosauri;

import java.io.IOException;

/**
 *
 * @author lin.elena
 */
public class Dinosauri {

    /**
     * @param args the command line arguments
     * @throws IOException se il file non esiste
     */
    public static void main(String[] args) throws IOException {
        Giocatore g1 = new Giocatore();
        Giocatore g2 = new Giocatore();
        
        Gestore gioco = new Gestore("mazzo.txt", g1, g2);
        
        gioco.distribuzioneCarte();
        
        boolean ris = false;
        while(!ris){
            ris = gioco.start();
        }
    }
    
}
