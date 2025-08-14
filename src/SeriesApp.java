import java.util.Scanner;

public class SeriesApp  extends Series {

    public static void main(String[] args) {

        System.out.println("LATEST SERIES - 2025");
        System.out.println("**********************************************************");

        Scanner input = new Scanner(System.in);
        Series manager = new Series();

        String start;

        do {
            System.out.println("Enter (1) to launch menu or any other key to exit:");
            start = input.nextLine();

            if ("1".equals(start)) {
                manager.showMenu();
            } else {
                System.out.println("Application closed.");
            }
        } while ("1".equals(start));


    }
}

