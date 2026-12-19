package Revisions;

public class nine {

    public static int factorialRecursive(int n){
        if(n==0 || n==1){
            return 1;
        }else{
            return n * factorialRecursive(n-1);
        }
    }

    public static int factorialIterative(int n){
        if(n==0 || n==1){
            return 1;
        }
        int fac = 1;
        for(int i =1; i<=n; i++){
            fac *= i;
        }
        return fac;
    }
    public static void multiply(int n){
        for(int i = 1; i<=10; i++){
            System.out.format("%d X %d = %d\n", n, i, n*i);
        }
    }

    public static int fibonacci(int n){
        if(n==1 || n==2){
            return n-1;
        }else{
            return fibonacci(n-1) + fibonacci(n-2);
        }
    }

    public static boolean isSorted(int[]arr){
        for(int i = 1; i<arr.length; i++){
            if(arr[i-1]>arr[i]){
                    return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        multiply(19);
        int n = 4;
        System.out.println("The index " + n + " in a Fibonacci Series is : " + fibonacci(n));
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("Is arr1 sorted? " + isSorted(arr1));
        int num1 = 5;
        System.out.println("Factorial of the numbers using recursive is : " + factorialRecursive(num1));
        int num2 = 6;
        System.out.println("Factorial of the numbers using iterative is : " + factorialIterative(num2));
    }
}