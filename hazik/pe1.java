/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author F00rkaS
 */
public class pe1 {

    public static void main(String[] args) {
        int x = 0;
        for (int i = 0; i < 1000; i++) {
            if(i%3==0 || i%5==0)
            {
                x+=i;
            }
        }
        System.err.println(""+x);

    }
}
