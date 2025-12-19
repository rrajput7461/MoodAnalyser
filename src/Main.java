import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mood message: ");
        String userMood = sc.nextLine();
        MoodAnalyser moodAnalyser = new MoodAnalyser(userMood);
        String mood = moodAnalyser.analyseMood();
        System.out.println("Detected Mood: " + mood);
        sc.close();
    }
}
