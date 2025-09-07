
package prog6121b;
import java.util.Scanner;
import java.util.ArrayList;
public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void CaptureSeries() {
        System.out.println("*");
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*");

        SeriesModel s = new SeriesModel();

        System.out.print("Enter the series id: ");
        s.SeriesId = scanner.nextLine();

        System.out.print("Enter the series name: ");
        s.SeriesName = scanner.nextLine();

        while (true) {
            System.out.print("Enter the series age restriction: ");
            String input = scanner.nextLine();
            try {
                int age = Integer.parseInt(input);
                if (age >= 2 && age <= 18) {
                    s.SeriesAge = String.valueOf(age);
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
        }

        System.out.print("Enter the number of episodes for " + s.SeriesName + ": ");
        s.SeriesNumberOfEpisodes = scanner.nextLine();

        seriesList.add(s);
        System.out.println("Series processed successfully!!!");
    }

    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                found = s;
                break;
            }
        }
        if (found != null) {
            System.out.println("SERIES ID: " + found.SeriesId);
            System.out.println("SERIES NAME: " + found.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + found.SeriesAge);
            System.out.println("SERIES NUMBER OF EPISODES: " + found.SeriesNumberOfEpisodes);
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                found = s;
                break;
            }
        }
        if (found != null) {
            System.out.print("Enter the series name: ");
            found.SeriesName = scanner.nextLine();

            while (true) {
                System.out.print("Enter the age restriction: ");
                String input = scanner.nextLine();
                try {
                    int age = Integer.parseInt(input);
                    if (age >= 2 && age <= 18) {
                        found.SeriesAge = String.valueOf(age);
                        break;
                    } else {
                        System.out.println("You have entered an incorrect series age!!!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            }

            System.out.print("Enter the number of episodes: ");
            found.SeriesNumberOfEpisodes = scanner.nextLine();

            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();
        SeriesModel found = null;
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equals(id)) {
                found = s;
                break;
            }
        }
        if (found != null) {
            System.out.println("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete.");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("y")) {
                seriesList.remove(found);
                System.out.println("*");
                System.out.println("Series with Series Id: " + id + " WAS deleted!");
                System.out.println("*");
            } else {
                System.out.println("Deletion cancelled.");
            }
        } else {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public void SeriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series captured yet.");
            return;
        }
        int counter = 1;
        for (SeriesModel s : seriesList) {
            System.out.println("Series " + counter);
            System.out.println("*");
            System.out.println("SERIES ID: " + s.SeriesId);
            System.out.println("SERIES NAME: " + s.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + s.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + s.SeriesNumberOfEpisodes);
            System.out.println("*");
            counter++;
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Exiting Application... Goodbye!");
        
    }
}

