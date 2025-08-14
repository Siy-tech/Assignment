import java.util.Scanner;

public class Main {
    Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("LATEST SERIES - 2025");
        System.out.println("**********************************************************");
        System.out.println("Enter (1) to launch menu or any other key to exit:");
        String start = input.nextLine();

        if(start.equals("1")){
            showMenu();
        }else {
            System.out.println("Application closed.");
        }
    }

    public static void showMenu(){
        System.out.println("\n Please select one of the following menu items:");
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction.");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025.");
        System.out.println("(6) Exit application.");
        System.out.print("Enter choice:");

        String choice = input.nextLine();

        switch(choice) {
            case "1":
                captureSeries();
                break;
            case "2":
                searchSeries();
                break;
            case "3":
                updateAgeRestriction();
                break;
            case "4":
                deleteSeries();
                break;
            case "5":
                printReport();
                break;
            case "6":
                System.out.println("Goodbye !");
                return;
            default:
                System.out.println("Invalid choice. Try again.");

        }
    }
}

