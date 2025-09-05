package rangeexpander.com;
import java.util.*;

public class Stage1RangeExpander {

    // expand  ranges 
    public static List<Integer> expandRange(String text) {
        List<Integer> nums = new ArrayList<>();

        // remove quotes if any
        text = text.replace("\"", "").replace("'", "").trim();

        // seprated by commas
        String[] tokens = text.split(",");

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();//trim() removes spaces before and after the text.
            if (token.isEmpty()) {
            	continue;
            }
            if (token.contains("-")) { // range
                String[] range = token.split("-");
                if (range.length != 2) {
                    System.out.println("Bad range: " + token);
                    continue;
                }
                int start, end;
                try {
                    start = Integer.parseInt(range[0].trim());// We use parseInt() to convert a string  into an integer
                    end = Integer.parseInt(range[1].trim());
                } catch (Exception e) {
                    System.out.println("invalid Range: " + token);
                    continue;
                }

                for (int n = start; n <= end; n++) {
                    nums.add(n);
                }
            } else { // single number
                try {
                    nums.add(Integer.parseInt(token));
                } catch (Exception e) {
                    System.out.println("Invalid token: " + token);
                }
            }
        }

        return nums;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);// scanner to take userInput

        System.out.print("Enter ranges/numbers: ");
        String input = sc.nextLine();

        List<Integer> ans = expandRange(input);
        System.out.println("Expanded numbers: " + ans);

        sc.close();
    }
}
