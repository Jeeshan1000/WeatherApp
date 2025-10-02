import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;
import java.util.Scanner;

public class WeatherApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter city name: ");
        String city = sc.nextLine();

        System.out.print("Enter country code (e.g. IN for India, US for United States): ");
        String country = sc.nextLine();

        String apiKey = "3b863ae8e0cf8d9bae1032e29279bc1b"; // api weatherkey
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                            + city + "," + country + "&appid=" + apiKey + "&units=metric";

        try {
            // API call
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Response read
            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // JSON parse
            JSONObject obj = new JSONObject(response.toString());

            String cityName = obj.getString("name");
            double temp = obj.getJSONObject("main").getDouble("temp");
            String weather = obj.getJSONArray("weather").getJSONObject(0).getString("description");

            System.out.println("\n--- Weather Report ---");
            System.out.println("City: " + cityName);
            System.out.println("Temperature: " + temp + "°C");
            System.out.println("Condition: " + weather);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
