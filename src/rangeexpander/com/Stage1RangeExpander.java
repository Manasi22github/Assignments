package rangeexpander.com;
import java.util.*;

// This class is for Stage 1
// It only handles simple ranges like "1-3,5"
public class Stage1RangeExpander {

    // Function to expand the input string into numbers
    public List<Integer> expand(String input) {
        List<Integer> result = new ArrayList<>();

        // Split the input by commas
        String[] parts = input.split(",");

        // Loop through each part
        for (String part : parts) {
            if (part.contains("-")) {
                // If it has a dash, then it is a range
                String[] bounds = part.split("-");
                int start = Integer.parseInt(bounds[0]); // first number
                int end = Integer.parseInt(bounds[1]);   // second number

                // Add numbers from start to end
                for (int i = start; i <= end; i++) {
                    result.add(i);
                }
            } else {
                // If it is not a range, just a single number
                result.add(Integer.parseInt(part));
            }
        }

        return result;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user for input
        System.out.print("Enter numbers and ranges: ");
        String input = sc.nextLine();
        input = input.replace("\"", "").replace("'", "").trim();
        // Create object of our expander
       Stage1RangeExpander expander = new Stage1RangeExpander();

        // Call expand function
        List<Integer> expanded = expander.expand(input);

        // Print the result
        System.out.println("Expanded list: " + expanded);

        sc.close();
    }
}