package Revisions;
import java.util.Scanner;
public class seven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter first number : ");
//        int a = sc.nextInt();
//        System.out.print("Enter second number : ");
//        int b = sc.nextInt();
//        System.out.print("Enter third number : ");
//        int c = sc.nextInt();
//        System.out.format("The sum of %d, %d, and %d is : %d", a, b, c, (a+b+c));

//        System.out.print("Enter marks of first subject : ");
//        int sci = sc.nextInt();
//        System.out.print("Enter marks of second subject : ");
//        int maths = sc.nextInt();
//        System.out.print("Enter marks of third subject : ");
//        int eng = sc.nextInt();
//        int total = (sci + maths + eng);
//        float percentage = (float) ((total*100)/300);
//        int noOfSubjects = 3;
//        int avg = (total/noOfSubjects);
//        float CGPA = (float) (avg/noOfSubjects);
//        System.out.println("Science : " + sci);
//        System.out.println("Mathematics : " + maths);
//        System.out.println("English : " + eng);
//        System.out.println("Total Marks : " + total);
//        System.out.println("Overall Percentage : " + percentage + " %");
//        System.out.println("Average Marks in each subject : " + avg);
//        System.out.println("CGPA of the student : " + CGPA);

//        System.out.print("Enter your name : ");
//        String name = sc.nextLine();
//        System.out.format("Hello %s, have a good day. ", name);

//        System.out.print("Enter the distance in KiloMeters: ");
//        int distance = sc.nextInt();
//        float mile = 0.621371f;
//        System.out.println("1 km = " + mile + " mile");
//        float convert = ( distance * mile );
//        System.out.println(distance + " km = " + convert + " miles");

//        System.out.print("Enter the integer : ");
//        boolean a = sc.hasNextInt();
//        if(a){
//            System.out.println("True, It's an integer");
//        }else {
//            System.out.println("False, It's not an integer");
//        }

//        float a = (7f/4f)*(9f/2f);
//        System.out.println(a);

//        char a = 'B';
//        char add = (char)(a+8);
//        System.out.println("Encrypted grade by adding 8 to it is : " + add);
//        add = (char)(add-8);
//        System.out.println("Decrypted grade to show the correct grade is : " + add);

//        int a = 87;
//        System.out.print("Enter the user's number : ");
//        int userNumber = sc.nextInt();
//        if (a>userNumber){
//            System.out.println("Given number is greater than the user number");
//        } else if (userNumber>a) {
//            System.out.println("User number is greater than the given number");
//        }
//        System.out.println("Given number : " + a);
//        System.out.println("User's number : " + userNumber);

//        int v = 19;
//        int u = 4;
//        int a = 2;
//        int s = 7;
//        float expression = (float) ((v*v)-(u*u))/(2*a*s);
//        System.out.println(expression);

//        int x = 7;
//        int expression = (x*49/x)+(35/x);
//        System.out.println(expression);

//        String a = "JONES";
//        String convert = a.toLowerCase();
//        System.out.println(convert);

//        String b = "My_name_is_Jack";
//        String convert = b.replace("_", " ");
//        System.out.println(convert);

//        String greet = "Dear <|name|>, Thanks a lot.";
//        String convert = greet.replace("<|name|>", "Microsoft");
//        System.out.println(convert);

//        System.out.println("Dear Harry,\nThis java course is nice.\nThanks a lot.");

//        System.out.print("Enter your Mathematics number : ");
//        int maths = sc.nextInt();
//        System.out.print("Enter your Science number : ");
//        int science = sc.nextInt();
//        System.out.print("Enter your English number : ");
//        int english = sc.nextInt();
//        int total = (maths+science+english);
//        int percentage = (total*100)/300;
//        System.out.println("Percentage = "+percentage+ " %");
//        if(percentage>=40 && maths>=33 && science>=33 && english>=33){
//            System.out.println("You've passed for the next year.");
//        } else {
//            if (percentage<40 && maths>=33 && science>=33 && english>=33){
//                System.out.println("You're failed because your percentage is low");
//            } else if (percentage>=40 && maths<33 && science>=33 && english>=33) {
//                System.out.println("You're failed because your mathematics marks is low");
//            } else if (percentage>=40 && maths>=33 && science<33 && english>=33) {
//                System.out.println("You're failed because your science marks is low");
//            } else if (percentage>=40 && maths>=33 && science>=33 && english<33) {
//                System.out.println("You're failed because your english marks is low");
//            } else if (percentage<40 && maths<33 && science>=33 && english>=33) {
//                System.out.println("You're failed because your percentage and mathematics marks are low");
//            } else if(percentage<40 && maths<33 && science<33 && english>=33){
//                System.out.println("You're failed because your percentage, mathematics and science marks are low");
//            } else if(percentage<40 && maths>=33 && science>=33 && english<33){
//                System.out.println("You're failed because your percentage and english marks are low");
//            }
//        }

//        int number = 2;
//        switch (number){
//            case 1:
//                System.out.println("Monday");
//            break;
//            case 2:
//                System.out.println("Tuesday");
//                break;
//            case 3:
//                System.out.println("Wednesday");
//                break;
//            case 4:
//                System.out.println("Thursday");
//                break;
//            case 5:
//                System.out.println("Friday");
//                break;
//            case 6:
//                System.out.println("Saturday");
//                break;
//            case 7:
//                System.out.println("Sunday");
//                break;
//        }

//        int year = sc.nextInt();
//        boolean isLeapYear = false;
//        if (year % 4 == 0) {
//            if (year % 100 == 0) {
//                if (year % 400 == 0) {
//                    isLeapYear = true;
//                }
//            } else {
//                isLeapYear = true;
//            }
//        }
//        if (isLeapYear) {
//            System.out.println(year + " is a leap year.");
//        } else {
//            System.out.println(year + " is not a leap year.");
//        }

//        System.out.println("Enter the website link : ");
//        String web = sc.nextLine();
//        if (web.endsWith(".com")){
//            System.out.println("It's a commercial website");
//        } else if (web.endsWith(".org")) {
//            System.out.println("It's an organizational website");
//        } else if (web.endsWith(".in")) {
//            System.out.println("It's an indian website");
//        }

//        int b = 1;
//        for(int i = 4; i>=b; i--){
//            for(int j = i; j>=b; j--) {
//                System.out.print("* ");
//            }
//            System.out.println(" ");
//        }
//
//        int a = 4;
//        for(int i = 1; i<=a; i++){
//            for(int j = 1; j<=i; j++){
//                System.out.print("* ");
//            }
//            System.out.println(" ");
//        }

//        int sum = 0;
//        int a = 10;
//        for(int i = 1; i<=a; i++){
//            sum = sum + i;
//        }
//        System.out.println("The sum of first n even numbers is : "+ sum);

//        int n = 10;
//        int sum = 0;
//
//        for (int i = 2; i <= 2 * n; i += 2) {
//            sum += i;
//        }
//
//        System.out.println("Sum of first " + n + " even numbers: " + sum);
//
//        int a = 10;
//        int add = 0;
//        for(int i = 0; i<=a; i++){
//            add = add + (2*i);
//        }
//        System.out.println("Sum of first " + a + " even numbers: " + add);

//        System.out.print("Choose a number for multiplication : ");
//        int num = sc.nextInt();
//        for(int i = 1; i<=10; i++){
//            System.out.format("%d X %d = %d",num, i, num*i);
//            System.out.println();
//        }

//        System.out.print("Choose a number for reverse multiplication : ");
//        int num = sc.nextInt();
//        for(int i = 10; i>=1; i--){
//            System.out.format("%d X %d = %d",num, i, num*i);
//            System.out.println();
//        }

//        int num = 8;
//        int sum =0;
//        for(int i = 1; i<=10; i++){
//            sum = sum + (num*i);
//        }
//        System.out.println(sum);

//        float[] arr = {1.0f, 2.0f, 3.0f, 4.0f, 5.0f};
//        float sum = 0;
//        for(float element:arr){
//            sum = sum + element;
//        }
//        System.out.println("The floating sum of the array is : " + sum);

//        int [] arr = {1,2,3,4,5,6};
//        int sum = 0;
//        for(int e = 0; e<=arr.length; e++){
//            sum = sum + e;
//        }
//        System.out.println(sum);

//        int[] arr = {76, 54, 67, 43, 59, 83};
//        int sum = 0;
//        for(int e:arr){
//            sum += e;
//        }
//        System.out.println("Total marks of all students in Physics : " + sum);
//        System.out.println("Average marks of students in Physics : " + sum/arr.length);

//        Naive way to find out whether an integer is present in the array or not
//        int[] arr = {1, 2, 3, 4, 5};
//        int arr5 = 3;
//        boolean present = false;
//        for(int e:arr){
//            if(e==arr5){
//                present= true;
//                break;
//            }
//        }

//        if(present){
//            System.out.println(arr5 + " is present in the Array");
//        } else{
//            System.out.println(arr5 + " is not present in the Array");
//        }

//        //Better way to find out whether an integer is present in the array or not
//        //Get the size of the array from the user
//        System.out.print("Enter the size of the array: ");
//        int size = sc.nextInt();
//        //Create an array of the given size
//        int[] arr = new int[size];
//        //Get the array elements from the user
//        System.out.println("Enter the array elements:");
//        for (int i = 0; i < size; i++) {
//            arr[i] = sc.nextInt();
//        }
//        //Get the integer to search for from the user
//        System.out.print("Enter the integer to search for: ");
//        int searchInt = sc.nextInt();
//
//        //Search for the integer in the array
//        boolean found = false;
//        for (int i = 0; i < size; i++) {
//            if (arr[i] == searchInt) {
//                found = true;
//                break;
//            }
//        }
//        //Print the result
//        if (found) {
//            System.out.println(searchInt + " is present in the array.");
//        } else {
//            System.out.println(searchInt + " is not present in the array.");
//        }

//        System.out.print("Enter the length of the array : ");
//        int l = sc.nextInt();
//        int[] a = new int[l];
//        System.out.println("Enter the elements of the array : ");
//        for(int i = 0; i<l; i++){
//            a[i] = sc.nextInt();
//        }
//
//        System.out.print("Enter the element you're searching for : ");
//        int s = sc.nextInt();
//        boolean f = false;
//        for(int e : a){
//            if (e==s){
//                f = true;
//                break;
//            }
//        }
//
//        if (f){
//            System.out.println(s + " is present in the array");
//        }else {
//            System.out.println(s + " isn't present in the array");
//        }

//        System.out.print("Enter the length of the array : ");
//        int l = sc.nextInt();
//        int [] arr = new int[l];
//        System.out.println("Enter elements of the array you want to reverse : ");
//        for (int i = 0; i<l; i++){
//            arr[i] = sc.nextInt();
//        }
//        int temp;
//        for(int j = 0; j<l/2; j++){
//            temp = arr[j];
//            arr[j] = arr[l-1-j];
//            arr[l-1-j] = temp;
//        }
//        System.out.print("Reversed Array : ");
//        for (int e: arr){
//            System.out.print(e + " ");
//        }

//        int [] arr = {83, 765, 633, 755, 98, 756, 437, 567, 54};
//        int max = arr[0];
//        for(int i = 1; i<arr.length; i++){
//            if (arr[i]>max){
//                max = arr[i];
//            }
//        }
//        System.out.println("The value of maximum element in the array is : " + max);

//        int [] arr = {83, 765, 633, 755, 98, 756, 437, 567, 54};
//        int min = arr[0];
//        for(int i = 1; i<arr.length; i++){
//            if (arr[i]<min){
//                min = arr[i];
//            }
//        }
//        System.out.println("The value of minimum element in the array is : " + min);


    }
}
