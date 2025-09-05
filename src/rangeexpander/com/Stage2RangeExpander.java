package rangeexpander.com;
import java.util.*;

public class Stage2RangeExpander {

    // expand numbers and ranges
    public static List<Integer> expandRange(String text) {
        List<Integer> nums = new ArrayList<>();

        if (text == null || text.length() == 0) {
            return nums; 
        }

        // seprated  by comma
        String[] tokens = text.split(",");

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();
            if (token.isEmpty()) 
            	continue;

            if (token.contains("-")) { 
                String[] range = token.split("-");
                if (range.length != 2) {
                    System.out.println("Bad range: " + token);
                    continue;
                }
                int start, end;
                try {
                    start = Integer.parseInt(range[0].trim());
                    end = Integer.parseInt(range[1].trim());
                } catch (Exception e) {
                    System.out.println("Invalid number in: " + token);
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
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ranges/numbers: ");
        String input = sc.nextLine().trim();

        // remove quotes if user typed them
        input = input.replace("\"", "").replace("'", "");

        List<Integer> ans = expandRange(input);
        System.out.println("Expanded numbers: " + ans);

        sc.close();
    }
}
