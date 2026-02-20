import java.util.Random;
import java.util.Scanner;

public class Testers {
    public static void main(String[] args){


        //problem 1
        //
//        LibraryBook user1 = new LibraryBook();
//
//        user1.setBookTitle("Prince");
//        user1.setAuthor("Mark Twain");
//        user1.setPages(574);
//
//        System.out.println("Book name: " + user1.getBookTitle());
//        System.out.println("Author: " + user1.getAuthor());
//        System.out.println("Number of Pages: " + user1.getPages());
//        System.out.println("Is Thick? : " + user1.isThick(574));
//
//        LibraryBook user2 = new LibraryBook();
//
//        user2.setPages(-87);
//
//        System.out.println("Book name: " + user2.getBookTitle());
//        System.out.println("Author: " + user2.getAuthor());
//        System.out.println("Number of Pages: " + user2.getPages());
//        System.out.println("Is Thick? : " + user2.isThick(-78));


        //problem 2
        //
//        Sensor[] array = new Sensor[5];
//        double total = 0;
//        for (int i = 0; i <= 4; i++){
//           double random = (Math.random() * 200) - 100;
//            array[i] = new Sensor("Tashkent", random);
//            total += random;
//        }
//        System.out.println("Average temperature: " + total/5);


        //problem 3
        //
//        Scanner input = new Scanner(System.in);
//
//        StepCounter userone = new StepCounter();
//        System.out.println("How many steps have 1st person walked?: ");
//        int steps1 = input.nextInt();
//        userone.walk(steps1);
//
//        StepCounter usertwo = new StepCounter();
//        System.out.println("How many steps have 2nd person walked?: ");
//        int steps2 = input.nextInt();
//        usertwo.walk(steps2);
//
//        System.out.println(userone.getIndividualSteps());
//        System.out.println(usertwo.getIndividualSteps());
//        System.out.println(userone.gettotalStepsAllUsers());
//        System.out.println(usertwo.gettotalStepsAllUsers());
//        userone.resetGlobalSteps();
//        System.out.println("Overall steps: " + userone.gettotalStepsAllUsers());
//        System.out.println("Overall steps: " + usertwo.gettotalStepsAllUsers());


        //problem 4
        //
//        Stopwatch watchrec = new Stopwatch();
//        watchrec.start();
//        for (int i = 1; i <= 1000000; i++) {
//            MathTool.factorial_recursive(20);
//        }
//        watchrec.stop();
//        System.out.println("Time in milliseconds: " + watchrec.getElapsedTime());
//
//        watchrec.start();
//        for (int i = 1; i <= 1000000; i++) {
//            MathTool.factorial_iterated(20);
//        }
//        watchrec.stop();
//        System.out.println("Time in milliseconds: " + watchrec.getElapsedTime());
    }
}
