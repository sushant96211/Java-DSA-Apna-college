
import java.util.Scanner;

public class trrafic {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter traffic light color:");
        String color = sc.nextLine().toLowerCase();

        switch (color) {
            case "red":
                System.out.println("STOP");
                break;

            case "yellow":
                System.out.println("WAIT");
                break;

            case "green":
                System.out.println("GO");
                break;

            default:
                System.out.println("Invalid color");
        }

        sc.close();
    }
}
