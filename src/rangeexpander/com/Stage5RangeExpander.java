

	package rangeexpander.com;
	import java.util.*;

	

	public class Stage5RangeExpander {

	    // method to expand input into numbers
	    public static List<Integer> expandRange(String str) {
	        List<Integer> nums = new ArrayList<>();

	        // remove quotes if user typed
	        str = str.replace("\"", "").replace("'", "").trim();

	        // seprated by comma  or semi-colon.
	        String[] parts = str.split(",");

	        for (int i = 0; i < parts.length; i++) {
	            String token = parts[i].trim();
	            if (token.length() == 0) continue;

	            int step = 1;
	            if (token.contains(":")) { // step part
	                int pos = token.indexOf(':');
	                try {
	                    step = Integer.parseInt(token.substring(pos + 1).trim());
	                } catch (Exception e) {
	                    System.out.println("Invalid step in: " + token);
	                    continue;
	                }
	                token = token.substring(0, pos).trim();
	            }

	            if (token.contains("-")) { // it's a range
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
	                    System.out.println("Not numbers: " + token);
	                    continue;
	                }

	                // expand range with step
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
	                    System.out.println("Invalid number: " + token);
	                }
	            }
	        }
	        return nums;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter Range or number  : ");
	        String input = sc.nextLine();

	        List<Integer> ans = expandRange(input);
	        System.out.println("Expanded numbers: " + ans);
	        sc.close();
	    }
	}
