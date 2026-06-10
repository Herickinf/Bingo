/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocion;

import bitwiseImp.Bitwise;

/**
 *
 * @author Heriberto Coronado
 */
public class ConjuntosB {
    Bitwise C [];
    int cant;

    public ConjuntosB(int numeroDeEle){
        int numeroDeBw= numeroDeEle/32;
        if(numeroDeEle%32!=0){
            numeroDeBw++;
        }
       this.C= new Bitwise[numeroDeBw];
       cant=numeroDeEle;
        for (int i = 0; i < numeroDeBw; i++) {
            C[i]= new Bitwise();
        }

    }
    public void insertar(int ele){
        if(ele <= cant){
            int numeroBitwise= calcularNumBitw(ele);
            int numeroDeBits= calcularNumBits(ele);
            C[numeroBitwise].Setbit1(numeroDeBits);
        }
    }
    public int calcularNumBitw(int ele){
        return ((ele-1)/32);
    }
    public int calcularNumBits(int ele){
        return ((ele-1)%32)+1;
    } 
    public void eliminar(int ele){
      if(ele <= cant){
            int numeroBitwise= calcularNumBitw(ele);
            int numeroDeBits= calcularNumBits(ele);
            C[numeroBitwise].Setbit0(numeroDeBits);
        }  
    }
    public boolean pertenece(int ele){
       
            int numeroBitwise= calcularNumBitw(ele);
            int numeroDeBits= calcularNumBits(ele);
            return (C[numeroBitwise].GetBit(numeroDeBits)==1);
            
    }

    @Override
    public String toString(){
        String S="C={ ";
        for (int i = 1; i <= cant; i++) {
            if(pertenece(i)){
               S=S+ i+",";
            }
        }
        S+="}";
        return S;
    }
    public static void main(String[] args) {
        ConjuntosB A= new ConjuntosB(100);
        A.insertar(4);
        A.insertar(23);
        A.insertar(2);
        System.out.println(A);
    }
}
