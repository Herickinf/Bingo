/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Random;

import bitwiseImp.Bitwise;

/**
 *
 * @author Heriberto Coronado
 */
public class Bolillero {
    
    Bitwise bol[];
    int cant;
    private final Random rg;
     public Bolillero(){
         rg= new Random();
        int numElemento=71;
        int numeroDeBw= numElemento/32;
        if(numElemento%32!=0){
            numeroDeBw++;
        }
       this.bol= new Bitwise[numeroDeBw];
       cant=0;
        for (int i = 0; i < numeroDeBw; i++) {
            bol[i]= new Bitwise();
        }
    }
    public int  sorteo(){
        if(cant!=71){
            int numG= rg.nextInt(1, 71);
            while(pertenece(numG)){
                numG= rg.nextInt(1, 71);
            }
            int numBitwise= calcularNumBitw(numG);
            int numBit= calcularNumBits(numG);
            bol[numBitwise].Setbit1(numBit);
            cant++;

             return numG;
        }else{
           return -1; 
        }
            
    }
      public int calcularNumBitw(int ele){
        return ((ele-1)/32);
    }
    public int calcularNumBits(int ele){
        return ((ele-1)%32)+1;
    } 
    public boolean pertenece(int ele){
        int numeroBitwise= calcularNumBitw(ele);
        int numeroDeBits= calcularNumBits(ele);
         return (bol[numeroBitwise].GetBit(numeroDeBits)==1);
            
    }

    public int getCant() {
        return cant;
    }

    public void reiniciar() {
    cant = 0;
}

    public static void main(String[] args) {
        Bolillero a= new Bolillero();
        for (int i = 0; i < 10; i++) {
            System.out.println(a.sorteo());
        }
        System.out.println(a.sorteo());
    }

 
}

