package Revisions;

public class one {
    static void addSomeNumbers(int ...num){
        System.out.println("Number of arguments : " + num.length);

        int sum = 0;
        for (int e:num){
            sum += e;
        }
        System.out.println("Addition of numbers using varargs : " + sum);
    }

    static void showNumbers(int ...num2){
        System.out.println("Number of arguments : " + num2.length);

        System.out.print("Showing the numbers using varargs : ");
        for (int e:num2){
            System.out.print(e + " ");
        }
    }
    public static void main(String [] args){
        addSomeNumbers(16872, 42068, 98375, 69542, 44376, 44354, 87547);
        addSomeNumbers(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        showNumbers(100, 101, 102, 103, 200, 201, 202, 203);
    }
}