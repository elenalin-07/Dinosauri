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
    private int nr;
    
    public Gestore(String f, Giocatore c1, Giocatore c2){
        filePath = f;
        fm = new FileManager(filePath);
        this.c1 = c1;
        this.c2 = c2;
        carteUscite = new Mazzo();
        nr = 1;
    }
    
    /*
    * @methon addCarte aggiunge le carte uscite al giocatore con il punteggio piu' alto
    * @param g giocatore con il punteggio piu' alto
    */
    public void addCarte(Giocatore g){
        int size = carteUscite.getSize();
        if(carteUscite.getSize() > 0){
            for(int i = 0; i < size; i++){
                g.addCartaVinta(carteUscite.getPrimaCarta());
                carteUscite.removePrimaCarta();
            }
        }
    }
    
    /* 
    * @methon strat simulazione del gioco
    */
    public boolean start(){
        System.out.println("ruolo " + nr);
        Carta cg1 = c1.lanciaCarta();
        System.out.println("giocatore 1: " + cg1.getColore());
        
        carteUscite.addCarta(cg1);
                
        Carta cg2 = c2.lanciaCarta();
        System.out.println("giocatore 2: " + cg2.getColore());
        
        carteUscite.addCarta(cg2);
        
        Carta ris = checkPunteggi(cg1, cg2);
        if(ris != null){
            if(ris.equals(cg1)){
                System.out.println("la carta del giocatore 1 ha il punteggio maggiore");
                addCarte(c1);
            }
            else if(ris.equals(cg2)){
                System.out.println("la carta del giocatore 2 ha il punteggio maggiore");
                addCarte(c2);
            }
        }
        else{
            System.out.println("pari");
        }
        
        System.out.println("\npunteggi:\ngiocatore1: " + c1.getPunteggi() + "\ngiocatore: " + c2.getPunteggi() + "\n");
        
        if(checkNumCarte()){
            if(c1.getPunteggi() < c2.getPunteggi()){
                System.out.println("giocatore 2 ha vinto");
            }
            else if(c1.getPunteggi() > c2.getPunteggi()){
                System.out.println("giocatore 1 ha vinto");
            }
            else{
                System.out.println("parita'");
            }
            return true;
        }
        
        nr++;
        return false;
    }
    /*
    * @methon checkNumCarte controlla se le carte in mano sono finite
    */
    public boolean checkNumCarte(){
        if(c1.getNumCarte() == 0 || c2.getNumCarte() == 0){
            return true;
        }
        
        return false;
    }
    
    /*
    * @param c1 carta lanciata dal giocatore 1
    * @param c2 carta lanciata dal giocatore 2
    */
    public Carta checkPunteggi(Carta c1, Carta c2){
        if(c1.getPunteggi() < c2.getPunteggi()){
            return c2;
        }
        else if(c1.getPunteggi() > c2.getPunteggi()){
            return c1;
        }
        return null;
    }
    
    /*
    * @throw IOException se il file non esiste
    */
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
