/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bitwiseImp;

/**
 *
 * @author Heriberto Coronado
 */
public class Bitwise {
    int x;
    public Bitwise(){
        this.x=0;
    }
    public void Setbit1(int pos){
        if(pos >=1 && pos <=32){
            int mask=1;
            mask=mask<<pos-1;
            x=x|mask;
        }
    }
    public void Setbit0(int pos){
        if(pos >=1 && pos <=32){
           int mask=1;
           mask=mask<<pos-1;
           mask=~mask;
           x=x&mask;
        }
    }
    public int GetBit(int pos){
        int mask=1;
        mask=mask<<pos-1;
        mask=mask&x;
        mask=mask>>>pos-1;
        return mask;
    }
    public String toString(){
       String S= "X= ";
        for (int i = 32; i >=1; i--) {
            S=S+""+GetBit(i);
        }
        return S;
    }
    public static void main(String[] args) {
        Bitwise A= new Bitwise();
        A.Setbit1(3);
        System.out.println(A.toString());
    }
    
}
