package Revisions;

public class five {
    static void multiply(int n){
        for(int i = 1; i<=10; i++){
            System.out.format("%d X %d = %d", n, i, n*i);
            System.out.println(" ");
        }
    }
    public static void main(String[] args){

        multiply(9);

        int a = 9;
        int sum = 0;
        for(int index = 1; index<=a; index++){
            sum = sum + index;
        }
        System.out.println("The sum of the factorial a is : " + sum);
    }
}