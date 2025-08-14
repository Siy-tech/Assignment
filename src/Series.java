import java.util.ArrayList;
import java.util.Scanner;

public class Series extends BaseSeries implements SeriesActions {

    private static ArrayList<TVSeries> seriesList = new ArrayList<>();
    private Scanner input = new Scanner(System.in);


    //method to capture series details
    public void captureSeries() {
        TVSeries series = new TVSeries(id, name, ageRestriction, episodes);

        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*************************************************");

        System.out.print("Enter the series id: ");
        series.id = input.nextLine();

        System.out.print("Enter the series name: ");
        series.name = input.nextLine();

        series.ageRestriction = validateAge();

        System.out.print("Enter the number of episodes for " + series.name + ": ");
        series.episodes = input.nextInt();
        input.nextLine();

        seriesList.add(new TVSeries(id, name, ageRestriction, episodes));
        System.out.println("Series processed successfully !!!");

    }


    //method to search series by id
    public void searchSeries() {
        System.out.print("Enter series id to search: ");
        String id = input.nextLine();
        boolean found = false;
        for (TVSeries s : seriesList) {
            if (s.getId()!= null && s.getId().equalsIgnoreCase(id)) {
                System.out.println(s);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Series  with series Id: " + id + " was not found.");
        }

    }

    //method to update series
    public void updateSeries() {
        System.out.print("Enter  the series id to update: ");
        String id = input.nextLine();
        for (TVSeries s : seriesList) {
            if (s.getId().equalsIgnoreCase(id)) {
                System.out.println("Updating series: " + s.name);

                System.out.print("Enter new name (leave blank to keep current): ");
                String name = input.nextLine();
                if (!name.isEmpty()) s.name = name;

                System.out.print(" Enter new age restriction (leave blank to keep current): ");
                String ageInput = input.nextLine();
                if (!ageInput.isEmpty()) {
                    try {
                        int age = Integer.parseInt(ageInput);
                        if (age >= 2 && age <= 18) {
                            s.ageRestriction = ageInput;
                        } else {
                            System.out.println("Invalid age. keeping current.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age format. Keeping current.");
                    }
                }

                System.out.print("Enter new number of episodes (leave blank to keep current): ");
                String episodes = input.nextLine();
                if (!episodes.isEmpty()) {
                    try {
                        s.episodes = Integer.parseInt(episodes);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Keeping current.");
                    }
                }

                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("No series found with ID: " + id);

    }

    //method to delete series
    public void deleteSeries() {
        System.out.print(" Enter series ID to delete:");
        String id = input.nextLine();
        for (TVSeries s : seriesList) {
            if (s.id.equalsIgnoreCase(id)) {
                System.out.print(" Are you sure you want to delete" + s.name + "?(y/n): ");
                String confirm = input.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    seriesList.remove(s);
                    System.out.println("------------------------------------------");
                    System.out.println("Series with Series Id :" + id + "WAS deleted !");
                    System.out.println("------------------------------------------");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;

            }
        }
        System.out.println("No series found with ID: " + id);

    }

    //method to print report
    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series  available.");
            return;
        }
        System.out.println("\n Series Report - 2025");
        System.out.println("-----------------------------------------------------");
        for (TVSeries s : seriesList) {
            displaySeries(s);
        }
    }


    public void displaySeries(TVSeries s) {
        System.out.println("Series ");
        System.out.println("--------------------------------------------------------");
        System.out.println("SERIES ID: " + s.id);
        System.out.println("SERIES NAME: " + s.name);
        System.out.println(" SERIES AGE RESTRICTION: " + s.ageRestriction);
        System.out.println("NUMBER OF EPISODES: " + s.episodes);
        System.out.println("--------------------------------------------------------");
    }


    public static void showMenu() {
        Scanner input = new Scanner(System.in);
        Series series = new Series();
        while (true) {
            System.out.println("\n Please select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series age restriction.");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025.");
            System.out.println("(6) Exit application.");
            System.out.print("Enter choice:");

            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    series.captureSeries();
                    break;
                case "2":
                    series.searchSeries();
                    break;
                case "3":
                    series.updateSeries();
                    break;
                case "4":
                    series.deleteSeries();
                    break;
                case "5":
                    series.seriesReport();
                    break;
                case "6":
                    System.out.println("Goodbye !");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");

            }
        }
    } }



