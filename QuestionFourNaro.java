import java.util.Scanner;
public class QuestionFourNaro {
    public static void main(String[] args) {
        try (// For loop: Record rainfall for 30 days
        Scanner input = new Scanner(System.in)) {
            double []rainFall = new double[30];
            for(int day = 0; day < 30; day++){
                System.out.println("Enter rainfall for day " + (day + 1) + ": ");
                rainFall[day] = input.nextDouble();
            }
            // While loop version
            int day = 0;
            while (day < 30) {
                System.out.print("Enter rainfall for day " + (day+1) + ": ");
                rainFall[day] = input.nextDouble();
                day++;
            }
        }
    }
}