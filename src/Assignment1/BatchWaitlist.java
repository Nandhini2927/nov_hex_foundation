package Assignment1;
	import java.util.*;
	public class BatchWaitlist {
	    public static void main(String[] args) {

	        String[] seats = new String[3];
	        Queue<String> waitlist = new LinkedList<>();

	        String[] learners = {
	            "Asha", "Ravi", "Meena", "Kiran", "Pooja"
	        };

	        // Learners join one by one
	        for (String name : learners) {

	            boolean added = false;

	            for (int i = 0; i < 3; i++) {
	                if (seats[i] == null) {
	                    seats[i] = name;
	                    added = true;
	                    break;
	                }
	            }

	            if (!added) {
	                waitlist.add(name);
	            }

	            System.out.println("\nJoin: " + name);
	            System.out.println("Seats: " + Arrays.toString(seats));
	            System.out.println("Waiting: " + waitlist);
	        }

	        // Ravi drops out
	        String drop = "Ravi";
	        boolean found = false;

	        for (int i = 0; i < 3; i++) {

	            if (drop.equals(seats[i])) {
	                found = true;

	                if (!waitlist.isEmpty()) {
	                    seats[i] = waitlist.poll();
	                } else {
	                    seats[i] = null;
	                }

	                break;
	            }
	        }

	        if (found) {
	            System.out.println("\n" + drop + " drops out");
	        } else {
	            System.out.println("\nName not found in batch");
	        }

	        System.out.println("Seats: " + Arrays.toString(seats));
	        System.out.println("Waiting: " + waitlist);
	    }
	}


