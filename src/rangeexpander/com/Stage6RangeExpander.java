package rangeexpander.com;


	
	import java.util.*;

	public class Stage6RangeExpander {


	    // expand numbers and avoid duplicates
	    public static List<Integer> expandRange(String text) {
	        // use LinkedHashSet to keep order and remove duplicates
	        Set<Integer> nums = new LinkedHashSet<>();

	        // remove quotes
	        text = text.replace("\"", "").replace("'", "").trim();

	        // seprated by commas
	        String[] tokens = text.split(",");

	        for (String t : tokens) {
	            String token = t.trim();
	            if (token.isEmpty()) continue;

	            if (token.contains("-")) { // it's a range
	                String[] range = token.split("-");
	                if (range.length != 2) {
	                    System.out.println("Bad range: " + token);
	                    continue;
	                }

	                try {
	                    int start = Integer.parseInt(range[0].trim());
	                    int end = Integer.parseInt(range[1].trim());

	                    // handle both normal and reverse
	                    if (start <= end) {
	                        for (int i = start; i <= end; i++) nums.add(i);
	                    } else {
	                        for (int i = start; i >= end; i--) nums.add(i);
	                    }

	                } catch (Exception e) {
	                    System.out.println("Invalid number in: " + token);
	                }

	            } else { 
	                try {
	                    nums.add(Integer.parseInt(token));
	                } catch (Exception e) {
	                    System.out.println("Invalid token: " + token);
	                }
	            }
	        }

	        // convert set back to list
	        return new ArrayList<>(nums);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter ranges/numbers: ");
	        String input = sc.nextLine();

	        List<Integer> ans = expandRange(input);
	        System.out.println("Expanded: " + ans);

	        sc.close();
	    }
	
	}


