import java.util.ArrayList;
import java.util.Scanner;

public abstract class BaseSeries {

    protected String id;
    protected String name;
    protected String ageRestriction;
    protected int episodes;
    protected Scanner input = new Scanner(System.in);
    protected static ArrayList<TVSeries> seriesList = new ArrayList<>();


    public BaseSeries() {
    }

    public BaseSeries(String id, String name, String ageRestriction, int episodes) {
        this.id = id;
        this.name = name;
        this.ageRestriction = ageRestriction;
        this.episodes = episodes;
    }


    protected String validateAge() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String ageInput = input.nextLine();
            try {
                int age = Integer.parseInt(ageInput);
                if (age >= 2 && age <= 18) {
                    return String.valueOf(age);
                } else {
                    System.out.println(" You have entered an incorrect series age !!!");
                    System.out.println("Please re-enter the series age >>");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age !!!");
                System.out.println("Please re-enter the series age >>");
            }
        }
    }

    public String getId() {
        return id;
    }

    public String toString() {
        return " Series ID: " + id +
                "\nName: " + name +
                "\nAge Restriction: " + ageRestriction +
                "\nEpisodes: " + episodes;
    }

}