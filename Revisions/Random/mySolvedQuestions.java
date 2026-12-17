package Revisions;
import java.util.Scanner;

public class mySolvedQuestions {
    static String model;
    public static void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter model name: ");
        model = scanner.nextLine();
    }

    public static void companies() {
        if (model.equalsIgnoreCase("HP")) {
            System.out.println("""
                    Model = HP
                    Price = 75,499\s
                    Display = 39.6 cm (15.6) diagonal, FHD (1920 x 1080)\s
                    Storage = 16 GB DDR4-3200 MHz RAM (2 x 8 GB)\s
                    Generation = 13th Generation Intel® Core™ i5 processor""");
        } else if (model.equalsIgnoreCase("Asus")) {
            System.out.println("""
                    Model = Asus\s
                    Price = 53,679\s
                    Display = 15.6-inch (35.56cm), FHD (1920 x 1080)\s
                    Storage = 512GB M.2 NVMe PCIe 4.0 SSD\s
                    Generation = Windows 11 Home Single Language""");
        } else if (model.equalsIgnoreCase("Lenovo")) {
            System.out.println("""
                    Model = Lenovo\s
                    Price = 92,491\s
                    Display = 39.62cms (15.6) FHD (1920 x 1080)\s
                    Storage = 512 GB SSD M.2 2242 PCIe Gen4 TLC\s
                    Generation = 13th Generation Intel® Core™ i7-13650HX Processor""");
        } else if (model.equalsIgnoreCase("Dell")) {
            System.out.println("""
                    Model = Dell\s
                    Price = 77,490\s
                    Display = 14.0 FHD+ WVA True-life Touch Narrow Border 250 nits\s
                    Storage = 512GB SSD\s
                    Generation = Windows 11 Home + Office H&S 2021""");
        } else {
            System.out.println("Model not found.");
        }
    }

    static int sum(int m){
        if(m==0 || m==1){
            return 1;
        }else {
            int sum =0;
            for (int i = 1; i<=m; i++){
                sum  = sum + i;
            }
            return sum;
        }
    }

    public static void main(String[] args) {
        int sumEven = 0;
        int n = 6;
        for(int i = 0; i<n; i++){
            sumEven = sumEven + (2*i);
        }
        System.out.println("The sum of first five n even numbers is : " + sumEven);
        input();
        companies();
        int num = 6;
        System.out.println("The sum of the given natural number is : " + sum(num));
    }
}

