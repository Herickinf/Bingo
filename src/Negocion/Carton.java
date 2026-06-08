/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocion;

import java.util.Random;


/**
 *
 * @author Heriberto Coronado
 */
public class Carton {
   int numero[];   //<====
   Bitwise marca; 

  public Carton(){
      numero= new int[20];
      marca= new Bitwise();
  }
  
  public void generarNumeros(){
      Random r= new Random();
     
      for (int i = 0; i < 20; i++) {
          int g= r.nextInt(1, 71);
          if(!pertenece(g)){
               numero[i]=g;
          }else{
             while(pertenece(g)){
                  g= r.nextInt(1, 71);
             }   
             numero[i]=g;
          }
          
      }
  }
  public void marcar( int bolilla){   
      for (int i = 0; i < 20; i++) {
          if(bolilla ==numero[i]){
              marca.Setbit1(i+1);
              return ;
          }
      }
      
  }
  public String mostraMarca(){
      int cant=0;
      String S="";
      for (int i = 0; i < 20; i++) {
          cant++;
          S+=marca.GetBit(i+1)+"\t";
          if(cant==5){
             S+="\n";
             cant=0;
          }
      }
      return S;
  }
  public boolean esGanador(){
      boolean esGanador=true;
      for (int i = 1; i <=20; i++) {
          if(marca.GetBit(i)==0){
             esGanador=false; 
          }
      }
      return esGanador;
  }
  public boolean pertenece(int ele){
      int i=0;
      while(i < numero.length && numero[i]!=ele){
          i++;
      }
       return i< numero.length;
  }
   @Override
  public String toString(){
   String S="";
   int cant=0;
      for (int i = 0; i < 20; i++) {
          cant++;
          S+=numero[i]+"\t";
          if(cant==5){
              S+="\n";
              cant=0;
          }
      }
   return S;   
  }
    public static void main(String[] args) {
        Carton A= new Carton();

        A.generarNumeros();
        A.marcar(5);
        System.out.println(A.mostraMarca());
        System.out.println(A.toString());
       
    }
}

