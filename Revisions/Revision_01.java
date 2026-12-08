package revision;

import java.util.Scanner;

public class Revision_01 {
    public static void main(String[] args) {
        // Getting User Input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Physics Number : ");
        int a = sc.nextInt();
        System.out.print("Enter Your Chemistry Number : ");
        int b = sc.nextInt();
        System.out.print("Enter Your Mathematics Number : ");
        int c = sc.nextInt();
        float result = ((a + b + c)/500f)*100;
        System.out.println("Your overall Percentage is : " + result + "%");

    }
}
