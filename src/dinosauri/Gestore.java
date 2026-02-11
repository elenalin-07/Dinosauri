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
    
    public void addCarte(Giocatore g){
        for(int i = 0; i < carteUscite.getSize(); i++){
            g.addCarta(carteUscite.getPrimaCarta());
            carteUscite.removePrimaCarta();
        }
    }
    
    public boolean start(){
        Carta cg1 = c1.lanciaCarta();
        System.out.println("giocatore 1: " + cg1.getColore());
        
        Carta cg2 = c2.lanciaCarta();
        System.out.println("giocatore 2: " + cg2.getColore());
        
        Carta ris = checkPunteggi(cg1, cg2);
        if(ris.equals(cg1)){
            System.out.println("la carta del giocatore 1 ha il punteggio maggiore");
            addCarte(c1);
        }
        else if(ris.equals(cg2)){
            System.out.println("la carta del giocatore 2 ha il punteggio maggiore");
            addCarte(c2);
        }
        else{
            System.out.println("pari");
        }
        
        System.out.println("/npunteggi:/ngiocatore1: " + c1.getPunteggi() + "/ngiocatore: " + c2.getPunteggi());
        
        Giocatore v = checkNumCarte();
        if(v.equals(c1)){
            System.out.println("giocatore 1 ha vinto");
            return false;
        }
        else if(v.equals(c2)){
            System.out.println("giocatore 2 ha vinto");
            return false;
        }
        
        return true;
    }
    
    public Giocatore checkNumCarte(){
        if(c1.getNumCarte() == 0 && c2.getNumCarte() == 0){
            return null;
        }
        else{
            if(c1.getNumCarte() == 0){
                return c2;
            }
        }
        return c2;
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
