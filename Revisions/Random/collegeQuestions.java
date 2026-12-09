package Revisions;

import java.util.Scanner;
public class collegeQuestions {
    public static void main(String[] args) {
        int num = 2252;
        int rev = 0;
        for(int i = num; i != 0; i/=10){
            int digit = i % 10;
            rev = (rev*10) + digit;
        }
        System.out.println("Reversed Number : " + rev);

        int a,b,c,op;
        for(int i = 5; i>=0; i--){
            Scanner sc = new Scanner(System.in);
            System.out.print("Operation : ");
            op = sc.nextInt();
            System.out.print("Enter number a : ");
            a = sc.nextInt();
            System.out.print("Enter number b : ");
            b = sc.nextInt();
            if(op==1){
                c = a + b;
                System.out.format("%d + %d = %d", a,b,c);
            } else if (op==2) {
                c = a - b;
                System.out.format("%d - %d = %d", a,b,c);
            } else {
                System.out.println("Invalid Number");
            }
            System.out.println(" ");
        }

        int row = 3;
        int col = 5;
        for(int i = 1; i <= row; i++){
            for(int j = 1; j<= col; j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }

        for(char ALPHABET = 'A'; ALPHABET<='Z'; ALPHABET++){
            System.out.print(ALPHABET + " ");
        }

        System.out.println(" ");

        for(char alphabet = 'a'; alphabet<='z'; alphabet++){
            System.out.print(alphabet + " ");
        }

    }
}
