package rangeexpander.com;
import java.util.*;

public class Stage4RangeExpander {

    // method to expand ranges 
    public static List<Integer> expandRange(String text) {
        List<Integer> nums = new ArrayList<>();

        // remove quotes if user typed them
        text = text.replace("\"", "").replace("'", "").trim();

        // separated by comma
        String[] tokens = text.split(",");

        for (int i = 0; i < tokens.length; i++) {
            String t = tokens[i].trim();
            if (t.length() == 0) continue; // ignore empty tokens

            if (t.contains("-")) { 
                String[] range = t.split("-");
                if (range.length != 2) {
                    System.out.println("Bad range: " + t);
                    return null; // stop execution on error
                }

                int start, end;
                try {
                    start = Integer.parseInt(range[0].trim());
                    end = Integer.parseInt(range[1].trim());
                } catch (Exception e) {
                    System.out.println("It is an invalid number");
                    return null; // stop execution on error
                }

                // expand range in ascending or descending order
                if (start <= end) {
                    for (int n = start; n <= end; n++) {
                        nums.add(n);
                    }
                } else {
                    for (int n = start; n >= end; n--) {
                        nums.add(n);
                    }
                }
            } else {
                try {
                    nums.add(Integer.parseInt(t));
                } catch (Exception e) {
                    System.out.println("Invalid number: " + t);
                    return null; // stop execution on error
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ranges/numbers: ");
        String input = sc.nextLine();

        List<Integer> ans = expandRange(input);

        // only print when valid
        if (ans != null) {
            System.out.println("Expanded numbers: " + ans);
        }

        sc.close();
    }
}
