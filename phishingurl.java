import java.util.Scanner;
import java.util.regex.Pattern;

public class PhishingURLDetector {

    public static void checkURL(String url) {

        int score = 0;

        String[] suspiciousWords = {
                "login",
                "verify",
                "update",
                "secure",
                "bank",
                "free",
                "bonus",
                "paypal"
        };

        // Check URL length
        if (url.length() > 50) {
            score++;
            System.out.println("⚠ Long URL detected");
        }

        // Check number of dots
        if (url.chars().filter(ch -> ch == '.').count() > 3) {
            score++;
            System.out.println("⚠ Too many dots in URL");
        }

        // Check suspicious words
        for (String word : suspiciousWords) {
            if (url.toLowerCase().contains(word)) {
                score++;
                System.out.println("⚠ Suspicious word detected: " + word);
            }
        }

        // Check IP address pattern
        String ipPattern = "(http[s]?://)?(\\d{1,3}\\.){3}\\d{1,3}";
        if (Pattern.compile(ipPattern).matcher(url).find()) {
            score++;
            System.out.println("⚠ IP address used instead of domain");
        }

        // Check @ symbol
        if (url.contains("@")) {
            score++;
            System.out.println("⚠ '@' symbol detected");
        }

        // Final Result
        System.out.println("\n--- RESULT ---");

        if (score == 0) {
            System.out.println("✅ Safe URL");
        } else if (score <= 2) {
            System.out.println("⚠ Possibly Suspicious URL");
        } else {
            System.out.println("❌ Phishing URL Detected");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter URL: ");
        String url = sc.nextLine();

        checkURL(url);

        sc.close();
    }
}