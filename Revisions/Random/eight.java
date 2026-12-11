package Revisions;

public class eight {
    public static void multiply(int a){
        for(int i=1; i<=10; i++){
            System.out.format("%d X %d = %d ", a, i, a*i);
            System.out.println(" ");
        }
    }

    public static void printStar(int b){
        for(int i =1; i<=b; i++){
            for(int j =1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }

    public static int recFac(int c){
        if (c==0 || c==1){
            return 1;
        }else {
            return c * recFac(c-1);
        }
    }

    public static void printStar2(int d){
        for(int i = d; i>=1; i--){
            for(int j = 1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println(" ");
        }
    }

    public static void sumArg(int... arr) {
        if (arr.length == 0) {
            System.out.println("No arguments provided.");
            return;
        }

        int sum = 0;
        for (int num : arr) {
            sum += num;
        }

        double avg = (double) sum / arr.length;
        System.out.println("Sum of the numbers passed in arguments is : " + sum);
        System.out.println("The average of numbers passed in arguments is : " + avg);
    }

    public static void temp(double celsius){
        double fahrenheit = (celsius*9/5)+32;
        System.out.format("%.2f ℃ : %.2f ℉\n", celsius, fahrenheit);
    }

    public static void main (String [] args){
        multiply(17);
        printStar(5);
        int num = 6;
        int result = recFac(num);
        System.out.println("Factorial of " + num + " is " + result);
        printStar2(5);
        sumArg(19, 62, 63, 44, 75);
        temp(21.5);
        System.out.println("Hello World !");
        System.out.println("Hey i am a program and i want to code more day by\nday i am improving myself as a programmer. If you\nwant to know what i am doing now then the answer\nis i am doing Software Development including HTML,\nCSS, JavaScript in Frontend and Java with MySQL\ndatabase in backend");
    }
}
