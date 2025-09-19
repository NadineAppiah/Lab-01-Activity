import java.util.Scanner;

public class FootballPlayer {
    public static void main(String[] args) {
        String name;
        int age;
        int height;
        int weight;
        int jersey_number;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = input.nextLine();
        System.out.print("Enter your age: ");
        age = input.nextInt();
        System.out.print("Enter your height: ");
        height = input.nextInt();
        System.out.print("Enter your weight: ");
        weight = input.nextInt();
        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextInt();

        System.out.println("Your player name is - " + name);
        System.out.println("Your age is - " + age);
        System.out.println("Your height is - " + height);
    }
}
