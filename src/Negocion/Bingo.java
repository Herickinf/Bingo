/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocion;
/**
 *
 * @author Heriberto Coronado
 */
public class Bingo {
    
    Carton[] Carton;
    Bolillero Bolillero;
    int Cartones; 
    public Bingo(int cantCartones) {
        Carton= new Carton[cantCartones];
        for (int i = 0; i < cantCartones; i++) {
            Carton[i]= new Carton();
        }
        Bolillero= new Bolillero();
        Cartones= cantCartones;
    }
    public void jugar(){
        for (int i = 0; i < Cartones; i++) {
            Carton[i].generarNumeros();
          System.out.println(Carton[i]+"\n"); 
        }
         int cant=1;
         boolean esGanador=false;
        while(!esGanador){
           
            int num= Bolillero.sorteo();
            System.out.println("Salida: "+num+"\t");
            for (int i = 0; i < Cartones; i++) {
               Carton[i].marcar(num);
               if(Carton[i].esGanador()){
                   esGanador=true;
                   System.out.println("GANADOR LA CARTILLA: "+(i+1));
                   break;
               }
            }
            
            cant++;
        }
        for (int i = 0; i < Cartones; i++) {
            System.out.println(Carton[i].mostraMarca());
        }
        
    }
    
    public static void main(String[] args) {
        Bingo A= new Bingo(30);
        A.jugar();
        
    }
}
