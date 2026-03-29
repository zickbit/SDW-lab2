import java.util.Random;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int twoDigitNumber = 10 + random.nextInt(90);
        int threeDigitNumber = 100 + random.nextInt(900);

        String twoDigitStr = String.valueOf(twoDigitNumber);
        String threeDigitStr = String.valueOf(threeDigitNumber);

        System.out.println("Two-digit number: " + twoDigitStr);
        System.out.println("Three-digit number: " + threeDigitStr);

        int sumTwoDigit = sumOfDigits(twoDigitStr);
        int sumThreeDigit = sumOfDigits(threeDigitStr);

        int difference = sumTwoDigit - sumThreeDigit;

        System.out.println("Sum of digits of the two-digit number: " + sumTwoDigit);
        System.out.println("Sum of digits of the three-digit number: " + sumThreeDigit);
        System.out.println("Difference of digit sums: " + difference);

        System.out.println("\nTask 2");

        String text = "Java is a powerful programming language.\n"
                + "It is widely used for software development.\n"
                + "String processing in Java is very convenient!";

        System.out.println("Original text:");
        System.out.println(text);

        System.out.print("\nEnter k: ");
        int k = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter the string to insert: ");
        String insertString = scanner.nextLine();

        System.out.println("\nInput data:");
        System.out.println("k = " + k);
        System.out.println("String to insert = \"" + insertString + "\"");

        String processedText = processText(text, k, insertString);

        System.out.println("\nProcessed text:");
        System.out.println(processedText);

        scanner.close();
    }

    public static int sumOfDigits(String numberStr) {
        int sum = 0;
        for (int i = 0; i < numberStr.length(); i++) {
            sum += Character.getNumericValue(numberStr.charAt(i));
        }
        return sum;
    }

    public static String processText(String text, int k, String insertString) {
        StringBuilder result = new StringBuilder();

        Pattern pattern = Pattern.compile("[^.!?\\n]+[.!?]?");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            String sentence = matcher.group();

            if (sentence.trim().isEmpty()) {
                continue;
            }

            String processedSentence;

            if (k >= 0 && k < sentence.length()) {
                processedSentence = sentence.substring(0, k + 1) + insertString + sentence.substring(k + 1);
            } else {
                processedSentence = sentence;
            }

            result.append(processedSentence);

            if (matcher.end() < text.length() && text.charAt(matcher.end()) == '\n') {
                result.append("\n");
            } else {
                result.append(" ");
            }
        }

        return result.toString().trim();
    }
}