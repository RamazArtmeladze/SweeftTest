import java.util.ArrayList;
import java.util.List;

/*
შემოგდის რაოდენობა int n. დაწერე მეთოდი რომელიც დაბეჭდავს ყველა შესაძლო
კომბინაციას n რაოდენობის ფრჩხილების გახსნის და დახურვის.
მაგ: n=2 result={}{}, {{}}
 */


public class Parentheses{
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        backtrack(result, "", 0, 0, n);

        return result;
    }

    private void backtrack(List<String> result, String currentString, int openCount, int closeCount, int maxN) {
        if (currentString.length() == 2 * maxN) {
            result.add(currentString);
            return;
        }

        if (openCount < maxN) {
            backtrack(
                    result,
                    currentString + "{",
                    openCount + 1,
                    closeCount,
                    maxN
            );
        }

        if (closeCount < openCount) {
            backtrack(
                    result,
                    currentString + "}",
                    openCount,
                    closeCount + 1,
                    maxN
            );
        }
    }

    public static void main(String[] args) {
        Parentheses generator = new Parentheses();
        List<String> combinations = generator.generateParenthesis(4);

        System.out.println(combinations);
    }
}
