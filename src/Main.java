/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import Negocion.ConjuntosB;

/**
 *
 * @author Heriberto Coronado
 */
public class Main {
    public static void main(String [] args){
        ConjuntosB A= new ConjuntosB(50);
       
        A.insertar(56);
        A.insertar(50);
        A.eliminar(50);
 
        System.out.println(A.toString());
         /*java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FromCoj().setVisible(true);
            }
        });*/
    }
    
}