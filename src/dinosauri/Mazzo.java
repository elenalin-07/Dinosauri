/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dinosauri;

import java.util.ArrayList;

/**
 *
 * @author lin.elena
 */
public class Mazzo {
    private ArrayList<Carta> carte;
    
    public Mazzo(){
        carte = new ArrayList<>();
    }
    
    public void addCarta(Carta c){
        carte.add(c);
    }
    
    public void removePrimaCarta(){
        carte.remove(carte.get(0));
    }
    
    public Carta getPrimaCarta(){
        if(carte.get(0) != null){
            return carte.get(0);
        }
        return null;
    }
    
    public int calcolaPunteggi(){
        int p = 0;
        for(Carta c : carte){
            p += c.getPunteggi();
        }
        return p;
    }
    
    public int getSize(){
        return carte.size();
    }
}
