package rangeexpander.com;
import java.util.*;

public class Stage5RangeExpander {

    // method to expand input into numbers
    public static List<Integer> expandRange(String str) {
        List<Integer> nums = new ArrayList<>();

        // remove quotes if user typed
        str = str.replace("\"", "").replace("'", "").trim();

        // separated by comma
        String[] parts = str.split(",");

        for (int i = 0; i < parts.length; i++) {
            String token = parts[i].trim();
            if (token.length() == 0) continue; // ignore empty tokens

            int step = 1;
            if (token.contains(":")) { 
                int pos = token.indexOf(':');
                try {
                    step = Integer.parseInt(token.substring(pos + 1).trim());
                } catch (Exception e) {
                    System.out.println("Invalid step: " + token);
                    return null; //  invalid entry then return null
                }
                token = token.substring(0, pos).trim();
            }

            if (token.contains("-")) { // it's a range
                String[] range = token.split("-");
                if (range.length != 2) {
                    System.out.println("Bad range: " + token);
                    return null; 
                }
                int start, end;
                try {
                    start = Integer.parseInt(range[0].trim());
                    end = Integer.parseInt(range[1].trim());
                } catch (Exception e) {
                    System.out.println("Not numbers: " + token);
                    return null; 
                }

                // expand range with step
                if (step <= 0) {
                    System.out.println("Step must be positive: " + step);
                    return null;
                }

                if (start <= end) {
                    for (int n = start; n <= end; n += step) {
                        nums.add(n);
                    }
                } else {
                    for (int n = start; n >= end; n -= step) {
                        nums.add(n);
                    }
                }
            } else {
                // just a single number
                try {
                    nums.add(Integer.parseInt(token));
                } catch (Exception e) {
                    System.out.println("Invalid number " );
                    return null; 
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Range or number: ");
        String input = sc.nextLine();

        List<Integer> ans = expandRange(input);

        if (ans != null) { // print only if valid
            System.out.println("Expanded numbers: " + ans);
        }

        sc.close();
    }
}
