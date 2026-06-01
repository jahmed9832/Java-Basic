import java.util.Scanner;

public class condition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        if (num > 10) {
            System.out.println("Boro!");
        } else if (num == 10) {
            System.out.println("Shoman!");
        } else {
            System.out.println("Choto!");
        }

        int score = 85;
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        // Ternary operator
        int result = (num % 2 == 0) ? 10 : 20;
        System.out.println(result);

        // switch statements
        switch (num) {
            case 1 -> System.out.println("saturday");
            case 2 -> System.out.println("sunday");
            case 3 -> System.out.println("Monday");
            case 4 -> System.out.println("Tuesday");
            case 5 -> System.out.println("wednesday");
            case 6 -> System.out.println("Thursday");
            case 7 -> System.out.println("Friday");
            case 8, 9 -> System.out.println("haha hehe");
            default -> System.out.println("Not a valid day!");
        }
    }
}
