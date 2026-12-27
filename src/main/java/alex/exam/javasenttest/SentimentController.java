package alex.exam.javasenttest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class SentimentController {

    private static final List<String> POSITIVE_WORDS =
            List.of("good", "great", "happy", "excellent", "love");
    private static final List<String> NEGATIVE_WORDS =
            List.of("bad", "terrible", "sad", "awful", "hate");

    @GetMapping("/api/sentiment")
    public Map<String, String> analyze(@RequestParam(defaultValue = "") String text) {
        return Map.of(
                "sentiment", analyzeSentiment(text),
                "text", text
        );
    }

    private String analyzeSentiment(String text) {
        if (text == null || text.isBlank()) {
            return "neutral";
        }
        String lower = text.toLowerCase();
        if (POSITIVE_WORDS.stream().anyMatch(lower::contains)) {
            return "positive";
        }
        if (NEGATIVE_WORDS.stream().anyMatch(lower::contains)) {
            return "negative";
        }
        return "neutral";
    }
}