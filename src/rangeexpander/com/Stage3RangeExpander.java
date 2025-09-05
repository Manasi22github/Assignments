package rangeexpander.com;
import java.util.*;

public class Stage3RangeExpander {

    //  separators between numbers
    private static final String[] SEPS = {"..", " to ", "to", "~", "-"};

    public static List<Integer> expandRange(String text) {
        List<Integer> nums = new ArrayList<>();
        if (text == null || text.length() == 0) return nums;

        // seprated by comma
        String[] tokens = text.split(",");
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();
            if (token.isEmpty()) continue;

            String sep = null;
            int pos = -1;

            // check which separator is inside
            for (String s : SEPS) {
                pos = token.indexOf(s);
                if (pos >= 0) {
                    sep = s;
                    break;
                }
            }

            if (sep != null) {
                // if it has a range
                String left = token.substring(0, pos).trim();
                String right = token.substring(pos + sep.length()).trim();

                int start, end;
                try {
                    start = Integer.parseInt(left);
                    end = Integer.parseInt(right);
                } catch (Exception e) {
                    System.out.println("Bad range: " + token);
                    continue;
                }

                for (int n = start; n <= end; n++) {
                    nums.add(n);
                }
            } else {
                // single number
                try {
                    nums.add(Integer.parseInt(token));
                } catch (Exception e) {
                    System.out.println("Invalid number: " + token);
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ranges/numbers: ");
        String input = sc.nextLine();

        // remove quotes if any
        input = input.replace("\"", "").replace("'", "").trim();

        List<Integer> ans = expandRange(input);
        System.out.println("Expanded numbers: " + ans);

        sc.close();
    }
}
