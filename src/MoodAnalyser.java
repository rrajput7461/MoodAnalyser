public class MoodAnalyser {
    private String message;
    public MoodAnalyser(String message) {
        this.message = message;
    }
    public String analyseMood() throws MoodAnalysisException {
        try {
            if (message.isEmpty()) {
                throw new MoodAnalysisException(
                        MoodAnalysisException.ExceptionType.ENTERED_EMPTY,
                        "Mood should not be empty"
                );
            }
            if (message.contains("sad")) {
                return "SAD";
            } else {
                return "HAPPY";
            }
        } catch (NullPointerException e) {
            throw new MoodAnalysisException(
                    MoodAnalysisException.ExceptionType.ENTERED_NULL,
                    "Mood should not be null"
            );
        }
    }
}
