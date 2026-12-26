package Revisions;
import java.util.Scanner;
public class six {
    public static void main(String[]args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter Your Number : ");
        int a = scan.nextInt();
        for(int i = 1; i<=10; i++){
            System.out.format("%d X %d = %d", a, i, a*i);
            System.out.println(" ");
        }
    }
}