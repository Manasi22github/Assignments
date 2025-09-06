
package rangeexpander.com;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Stage 2 class
// This stage removes spaces and ignores empty parts
 public class Stage2RangeExpander {

    public List<Integer> expand(String input) {
        List<Integer> result = new ArrayList<>();

        // Seperated input by commas
        String[] parts = input.split(",");

        for (String part : parts) {
            part = part.trim();  // remove extra spaces

            if (part.isEmpty()) {
                continue;  // skip empty values
            }

            if (part.contains("-")) {
                // It is a range
                String[] bounds = part.split("-");
                int start = Integer.parseInt(bounds[0].trim());
                int end = Integer.parseInt(bounds[1].trim());

                // Add numbers in range
                for (int i = start; i <= end; i++) {
                    result.add(i);
                }
            } else {
                // Single number
                result.add(Integer.parseInt(part));
            }
        }

        return result;
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers and ranges: ");
        String input = sc.nextLine();
        input = input.replace("\"", "").replace("'", "").trim();
        Stage2RangeExpander expander = new Stage2RangeExpander();
        System.out.println("Expanded list: " + expander.expand(input));

        sc.close();
    }
}