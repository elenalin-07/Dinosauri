/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dinosauri;

/**
 *
 * @author lin.elena
 */
public class Carta {
    private String colore;
    private int punteggi;
    
    public Carta(String c){
        colore = c;
        punteggi = assegnaPunteggi();
    }
    
    public String getColore(){
        return colore;
    }
    
    public int assegnaPunteggi(){
        if(colore.equals("Rosso")){
            return 5;
        }
        else if(colore.equals("Verde")){
            return 3;
        }
        return 1;
    }
    
    public int getPunteggi(){
        return punteggi;
    }
}
