/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dinosauri;

import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author lin.elena
 */
public class Gestore {
    private Mazzo carteUscite;
    private String filePath;
    private FileManager fm;
    private Giocatore c1, c2;
    
    public Gestore(String f, Giocatore c1, Giocatore c2){
        filePath = f;
        fm = new FileManager(filePath);
        this.c1 = c1;
        this.c2 = c2;
    }
    
    public Carta checkPunteggi(Carta c1, Carta c2){
        if(c1.getPunteggi() < c2.getPunteggi()){
            return c2;
        }
        else if(c1.getPunteggi() > c2.getPunteggi()){
            return c1;
        }
        return null;
    }
    
    public void distribuzioneCarte() throws IOException{
        ArrayList<String> carte = fm.readFile();
        Carta c;
        
        for(int i = 0; i < carte.size(); i++){
            c = new Carta(carte.get(i));
            if(i % 2 == 0){
                c1.addCarta(c);
            }
            else{
                c2.addCarta(c);
            }
        }
    }
}
