/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author F00rkaS
 */
public class ep6 {

    public static int negyzetosszeg() {
        int ossz = 0;
        for (int i = 1; i <= 10; i++) {
            ossz = ossz + (i * i);
        }
        return ossz;
    }

    public static int osszegnegyzet() {
        int ossz = 0;
        for (int i = 1; i <= 10; i++) {
            ossz += i;
        }
        return ossz * ossz;
    }

    public static void main(String[] args) {

        int x = negyzetosszeg();
        int y = osszegnegyzet();

        System.out.println("" + x);

        System.out.println("" + y);

    }

}
