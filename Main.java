
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static HashMap<String, String> shortToLong = new HashMap<>();
    static HashMap<String, String> longToShort = new HashMap<>();
    static HashMap<String, Integer> clickCounts = new HashMap<>();

    static int counter = 1001;

    static String createShortURL(String longURL) {

        if (longToShort.containsKey(longURL)) {
            return longToShort.get(longURL);
        }

        String shortCode = "go" + counter++;

        shortToLong.put(shortCode, longURL);
        longToShort.put(longURL, shortCode);
        clickCounts.put(shortCode, 0);

        return shortCode;
    }

    static void openShortURL(String shortCode) {

        if (!shortToLong.containsKey(shortCode)) {
            System.out.println("Short URL not found.");
            return;
        }

        int clicks = clickCounts.get(shortCode) + 1;
        clickCounts.put(shortCode, clicks);

        System.out.println("Original URL: " + shortToLong.get(shortCode));
        System.out.println("Total Clicks: " + clicks);
    }

    static void displayAnalytics() {

        if (shortToLong.isEmpty()) {
            System.out.println("No URLs available.");
            return;
        }

        System.out.println("\n===== URL ANALYTICS =====");

        for (Map.Entry<String, String> entry : shortToLong.entrySet()) {

            String code = entry.getKey();
            String url = entry.getValue();

            System.out.println("\nShort URL: " + code);
            System.out.println("Original URL: " + url);
            System.out.println("Clicks: " + clickCounts.get(code));
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== URL SHORTENER =====");
            System.out.println("1. Create Short URL");
            System.out.println("2. Open Short URL");
            System.out.println("3. View Analytics");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter long URL: ");
                    String longURL = sc.nextLine().trim();

                    if (!longURL.matches("(?i)^https?://.+")) {
                        System.out.println("Enter a valid HTTP or HTTPS URL.");
                        break;
                    }

                    String shortCode = createShortURL(longURL);

                    System.out.println("Short URL created: " + shortCode);
                    break;

                case 2:
                    System.out.print("Enter short code: ");
                    String code = sc.nextLine().trim();

                    openShortURL(code);
                    break;

                case 3:
                    displayAnalytics();
                    break;

                case 4:
                    System.out.println("Thank you for using URL Shortener!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);

        sc.close();
    }
}
