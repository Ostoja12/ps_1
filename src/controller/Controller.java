/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.List;
import model.Autor;
import model.Knjiga;
import model.Zanr;

/**
 *
 * @author necao
 */
public class Controller {
    private List<Autor> listaAutora = new ArrayList();
    private List<Knjiga> listaKnjiga = new ArrayList();
    
    private static Controller instance = null;

    public static Controller getInstance() {
        if(instance == null)
        {
            instance = new Controller(); 
        }
        return instance;
    }
    
    private Controller() {
        Autor autor1 = new Autor("Ivo", "Andric", 1892, "Biografija autora Ive Andrica");
        Autor autor2 = new Autor("Danilo", "Kis", 1935, "Biografija Danila kisa");
        Autor autor3 = new Autor("Masa", "Selimovic", 1910, "Masa Selimovic je rodjen u BIH");
        
        Knjiga knjiga1 = new Knjiga("Na drini cuprija", autor1, "123456789", 1945, Zanr.POEZIJA);
        Knjiga knjiga2 = new Knjiga("Bašta, pepeo", autor2, "0987654321", 1982, Zanr.ISTORIJSKI);
        Knjiga knjiga3 = new Knjiga("Tvrdjava", autor3, "1122334455", 1970, Zanr.DETEKTIVSKI);
        
        listaKnjiga.add(knjiga1);
        listaKnjiga.add(knjiga2);
        listaKnjiga.add(knjiga3);
        
        listaAutora.add(autor1);
        listaAutora.add(autor2);
        listaAutora.add(autor3);
    }

    public List<Autor> getListaAutora() {
        return listaAutora;
    }

    public void setListaAutora(List<Autor> listaAutora) {
        this.listaAutora = listaAutora;
    }

    public List<Knjiga> getListaKnjiga() {
        return listaKnjiga;
    }

    public void setListaKnjiga(List<Knjiga> listaKnjiga) {
        this.listaKnjiga = listaKnjiga;
    }

    public void obrisiKnjigu(int selektovaniRed) {
        listaKnjiga.remove(selektovaniRed);
    }

    public void dodajKnjigu(Knjiga k1) {
       listaKnjiga.add(k1);
    }
    
}
