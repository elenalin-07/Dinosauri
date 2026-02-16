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
    private Mazzo carteVinte;
    
    public Giocatore(){
        carteInMano = new Mazzo();
        carteVinte = new Mazzo();
    }
    
    /*
    * @methon addCarta per distribuzione delle carte
    */
    public void addCarta(Carta c){
        carteInMano.addCarta(c);
    }
    
    /*
    * @methon addCartaVinta per aggiungere la carta vinta dal giocatore
    */
    public void addCartaVinta(Carta c){
        carteVinte.addCarta(c);
    }
    
    /*
    * @methon lanciaCarta restituisce la prima carta del mazzo e rimuove dal mazzo
    */
    public Carta lanciaCarta(){
        Carta cartaLanciata = carteInMano.getPrimaCarta();
        carteInMano.removePrimaCarta();
        return cartaLanciata;
    }
    
    public int getNumCarte(){
        return carteInMano.getSize();
    }
    
    public int getPunteggi(){
        punteggi = carteVinte.calcolaPunteggi();
        return punteggi;
    }
    
}
