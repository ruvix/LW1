package LW1;

import java.util.Scanner;
public class Q1 {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        String oddLength;
        System.out.println("Enter a odd length Word : ");
        oddLength= Scanner.next();
        int wordLength=oddLength.length();
        System.out.println(oddLength.substring(wordLength/2,(wordLength/2)+1));


    }
}
