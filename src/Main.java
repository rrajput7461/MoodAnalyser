import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mood message: ");
        String userInput = sc.nextLine();
        try {
            MoodAnalyser analyser = new MoodAnalyser(userInput);
            String mood = analyser.analyseMood();
            System.out.println("Detected Mood: " + mood);
        } catch (MoodAnalysisException e) {
            System.out.println("Exception Type: " + e.type);
            System.out.println("Message: " + e.getMessage());
        }
        sc.close();
    }
}
