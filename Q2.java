package LW1;

import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner Scanner =new Scanner(System.in);
        String firstname;
        System.out.println("Enter Your first name: ");
        firstname=Scanner.next();
        String middlename;
        System.out.println("Enter Your middle name: ");
        middlename=Scanner.next();
        String lastname;
        System.out.println("Enter Your middle name: ");
        lastname=Scanner.next();
        System.out.println(lastname+","+firstname+" "+middlename.substring(0,1));

    }
}
