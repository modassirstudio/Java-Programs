package Revisions;

public class object {
    static void emp(String name, String empId, int empSalary){
        System.out.println("Name : " + name);
        System.out.println("Id : " + empId);
        System.out.println("Salary : " + empSalary);
    }
    public static void main(String [] args){
        System.out.println("Hello World!");
        emp("Rohan", "1234", 40000);
        emp("Mohan", "2323", 60000);
    }
}
