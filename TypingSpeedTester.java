import java.util.Scanner;

public class TypingSpeedTester {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String sentence = "The quick brown fox jumps over the lazy dog";
            System.out.println("Type the following sentence as fast as you can:");
            System.out.println("\"" + sentence + "\"");
            
            System.out.println("\nPress Enter when you're ready...");
            sc.nextLine();
            
            long startTime = System.currentTimeMillis();
            String userInput = sc.nextLine();
            long endTime = System.currentTimeMillis();
            
            long timeTaken = endTime - startTime;
            double seconds = timeTaken / 1000.0;
            
            int wordsTyped = userInput.split("\\s+").length;
            
            System.out.println("\nTime taken: " + seconds + " seconds");
            System.out.println("Words typed: " + wordsTyped);
            
            if (userInput.equals(sentence)) {
                System.out.println("You typed it correctly!");
            } else {
                System.out.println(" There were some mistakes in your typing.");
            }
            
            double wpm = (wordsTyped / seconds) * 60;
            System.out.printf("Typing speed: %.2f WPM (words per minute)%n", wpm);
        }
    }
}
