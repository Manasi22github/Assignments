package rangeexpander.com;
import java.util.*;
import java.util.stream.Collectors;

public class Stages7RangeExpander {

    // expand Range
    public static List<Integer> expand(String input) {
        List<Integer> nums = new ArrayList<>();

        if (input == null || input.isEmpty()) 
        	return nums;
        
        // remove quotations marks
        input = input.replace("\"", "").replace("'", "").trim();

        // break input by commas
        String[] parts = input.split(",");
        for (String p : parts) {
            String token = p.trim();
            if (token.isEmpty()) 
            	continue;
            	

            if (token.contains("-")) {  
                String[] range = token.split("-");
                if (range.length != 2) 
                	continue;

                int start = Integer.parseInt(range[0].trim());
                int end   = Integer.parseInt(range[1].trim()); 
                
                if (start <= end) {
                    for (int i = start; i <= end; i++) nums.add(i);
                } else {
                    for (int i = start; i >= end; i--) nums.add(i);
                }
            } else {  
                nums.add(Integer.parseInt(token));
            }
        }
        return nums;
    }

    // list format
    public static String asList(List<Integer> nums) {
        return nums.toString();
    }

    // csv format
    public static String asCSV(List<Integer> nums) {
        String csv = nums.stream()
                         .map(String::valueOf)
                         .collect(Collectors.joining(","));
        return "\"" + csv + "\"";
    }

    // set format  {}
    public static String asSet(List<Integer> nums) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>(nums); // removes duplicates
        String inside = set.stream().map(String::valueOf).collect(Collectors.joining(", "));
        return "{" + inside + "}";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ranges/numbers: ");
        String input = sc.nextLine();

        List<Integer> expanded = expand(input);

        System.out.println("List → " + asList(expanded));
        System.out.println("CSV → " + asCSV(expanded));
        System.out.println("Set → " + asSet(expanded));

        sc.close();
    }
}
