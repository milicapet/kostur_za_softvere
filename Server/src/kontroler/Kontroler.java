/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import baza.DBBroker;

/**
 *
 * @author milic
 */
public class Kontroler {
    
    private DBBroker dbb;
    private static Kontroler instance;

    public static Kontroler getInstance() {
        if(instance==null){
            instance=new Kontroler();
        }
        return instance;
    }

    public Kontroler() {
        dbb=new DBBroker();
    }
    
    
    
}
