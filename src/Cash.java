import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Scanner;

public class Cash {

    public static void main(String[] args) {
        try {
            start();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void start() throws Exception {

        HashMap<Integer, String> currencyCodes = new HashMap<>();
        currencyCodes.put(1, "USD");
        currencyCodes.put(2, "CAD");
        currencyCodes.put(3, "EUR");
        currencyCodes.put(4, "HKD");
        currencyCodes.put(5, "INR");

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the Currency Converter!");

        System.out.println("Convert FROM:");
        System.out.println("1. USD  2. CAD  3. EUR  4. HKD  5. INR");
        String from = currencyCodes.get(sc.nextInt());

        System.out.println("Convert TO:");
        System.out.println("1. USD  2. CAD  3. EUR  4. HKD  5. INR");
        String to = currencyCodes.get(sc.nextInt());

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        convert(from, to, amount);

        System.out.println("Thank you for visiting!");
    }

    private static void convert(String from, String to, double amount) throws Exception {

        // ✅ Frankfurter API (NO KEY REQUIRED)
        String urlStr =
                "https://api.frankfurter.app/latest?amount=" +
                        amount + "&from=" + from + "&to=" + to;

        URL url = new URL(urlStr);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        String line;
        StringBuilder response = new StringBuilder();

        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();

        String json = response.toString();

        // extract converted value
        int idx = json.indexOf(to);
        String result = json.substring(idx + 5, json.indexOf("}", idx));

        System.out.println("Converted Amount = " + result);
    }
}
