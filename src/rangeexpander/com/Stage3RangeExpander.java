
package rangeexpander.com;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Stage 3 class
// This stage supports multiple range delimiters like -, .., to, ~
  public class Stage3RangeExpander {

    // List of delimiters 
    private String[] delimiters = {"-", "\\.\\.", "to", "~"};

    // Function to check which delimiter exists
    private String findDelimiter(String part) {
        for (String d : delimiters) {
            if (part.contains(d.replace("\\", ""))) {
                return d;
            }
        }
        return null; 
    }

    public List<Integer> expand(String input) {
        List<Integer> result = new ArrayList<>();
        String[] parts = input.split(",");

        for (String part : parts) {
            part = part.trim();
            if (part.isEmpty()) continue;

            String delimiter = findDelimiter(part);

            if (delimiter != null) {
                // If a delimiter is found, then it is a range
                String[] bounds = part.split(delimiter);
                int start = Integer.parseInt(bounds[0].trim());
                int end = Integer.parseInt(bounds[1].trim());

                for (int i = start; i <= end; i++) {
                    result.add(i);
                }
            } else {
                //  just a number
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
        Stage3RangeExpander expander = new Stage3RangeExpander();
        System.out.println("Expanded list: " + expander.expand(input));

        sc.close();
    }
}