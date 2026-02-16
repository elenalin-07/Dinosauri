/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dinosauri;

/**
 *
 * @author lin.elena
 */
public class Giocatore {
    private int punteggi;
    private Mazzo carteInMano;
    
    public Giocatore(){
        carteInMano = new Mazzo();
    }
    
    public void addCarta(Carta c){
        carteInMano.addCarta(c);
    }
    
    public Carta lanciaCarta(){
        Carta cartaLanciata = carteInMano.getPrimaCarta();
        carteInMano.removePrimaCarta();
        return cartaLanciata;
    }
    
    public int getNumCarte(){
        return carteInMano.getSize();
    }
    
    public int getPunteggi(){
        punteggi = carteInMano.calcolaPunteggi();
        return punteggi;
    }
    
}
