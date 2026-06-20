import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Currency Converter =====");

        System.out.print("Enter Base Currency (USD): ");
        String baseCurrency = sc.next().toUpperCase();

        System.out.print("Enter Target Currency (Example: INR): ");
        String targetCurrency = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        try {

            String apiUrl = "https://open.er-api.com/v6/latest/" + baseCurrency;

            URL url = new URL(apiUrl);
            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(connection.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String json = response.toString();

            String searchKey = "\"" + targetCurrency + "\":";

            int start = json.indexOf(searchKey);

            if (start == -1) {
                System.out.println("Target currency not found.");
                return;
            }

            start += searchKey.length();

            int end = json.indexOf(",", start);

            if (end == -1) {
                end = json.indexOf("}", start);
            }

            double exchangeRate =
                    Double.parseDouble(json.substring(start, end));

            double convertedAmount = amount * exchangeRate;

            System.out.println("\nExchange Rate: " + exchangeRate);
            System.out.printf("%.2f %s = %.2f %s%n",
                    amount,
                    baseCurrency,
                    convertedAmount,
                    targetCurrency);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}