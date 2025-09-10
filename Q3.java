package LW1;

import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        Scanner Scanner =new Scanner(System.in);
        System.out.println("Enter length in centimeters: ");
        float centi=Scanner.nextFloat();
        double inche= centi/2.54;
        double feet= (int)inche/12;
        double inches = inche%12;
        System.out.println(feet+" feets and"+" "+inches+"inches");


    }
}
