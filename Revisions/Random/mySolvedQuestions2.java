package Revisions;

public class mySolvedQuestions2 {
    public static void main(String []args){

        for(int i = 1; i<=5; i++){
            System.out.println(i);
            System.out.println("Break and Continue.");

            if (i == 2){
                System.out.println("ending the loop");
                break;
            }
        }

        for(int i = 1; i<=5; i++){
            if (i == 2){
                System.out.println("Continuing the loop");
                continue;
            }
            System.out.println(i);
            System.out.println("Break and Continue.");
        }
    }
}

