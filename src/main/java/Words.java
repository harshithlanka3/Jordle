import java.util.List;

final class Words {
    static final List<String> list = List.of(
        "acorn", "amber", "apple", "beach", "berry", "brave", "bread", "brush",
        "chair", "charm", "cloud", "coral", "crane", "creek", "dance", "dream",
        "earth", "ember", "field", "flame", "frost", "glass", "grape", "green",
        "honey", "house", "jelly", "lemon", "light", "maple", "metal", "mossy",
        "night", "ocean", "olive", "orbit", "paint", "pearl", "piano", "plaza",
        "quiet", "river", "robin", "scale", "shade", "shell", "shore", "skate",
        "smile", "space", "spoon", "stone", "storm", "table", "tiger", "trail",
        "train", "tulip", "viola", "watch", "water", "wheel", "world", "zebra"
    );

    static String[] score(String answer, String guess) {
        String[] colors = new String[5];
        int[] remaining = new int[26];
        // Reserve exact matches before allocating the remaining letters.
        for (int i = 0; i < 5; i++) {
            if (answer.charAt(i) == guess.charAt(i)) {
                colors[i] = "green";
            } else {
                remaining[answer.charAt(i) - 'a']++;
            }
        }
        for (int i = 0; i < 5; i++) {
            if (colors[i] == null) {
                int index = guess.charAt(i) - 'a';
                colors[i] = remaining[index] > 0 ? "gold" : "darkgray";
                if (remaining[index] > 0) {
                    remaining[index]--;
                }
            }
        }
        return colors;
    }
}
