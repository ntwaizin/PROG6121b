//ST10488958
//MPHIWA BUCIBO

package prog6121b;
import java.util.ArrayList;
import java.util.Scanner;

public class prog6121b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Series series = new Series();

        while (true) {
            System.out.println("");
            System.out.println("LATEST SERIES - 2025");
            System.out.println("");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String input = scanner.nextLine();
            if (!input.equals("1")) {
                break;
            }

            System.out.println("Please select one of the following menu items:");
            System.out.println("1) Capture a new series.");
            System.out.println("2) Search for a series.");
            System.out.println("3) Update series age restriction");
            System.out.println("4) Delete a series.");
            System.out.println("5) Print series report - 2025");
            System.out.println("6) Exit Application.");

            String option = scanner.nextLine();

            switch (option) {
                case "1":
                    series.CaptureSeries();
                    break;
                case "2":
                    series.SearchSeries();
                    break;
                case "3":
                    series.UpdateSeries();
                    break;
                case "4":
                    series.DeleteSeries();
                    break;
                case "5":
                    series.SeriesReport();
                    break;
                case "6":
                    series.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid menu option!");
            }
        }

        scanner.close();
    }
}
    




    
                   
