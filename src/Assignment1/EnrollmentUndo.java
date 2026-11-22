package Assignment1;
	import java.util.Scanner;
	import java.util.Stack;
	public class EnrollmentUndo {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Stack<String> stack = new Stack<>();
	        int choice;

	        do {
	            System.out.println("\n1. Enroll learner");
	            System.out.println("2. Undo last enrollment");
	            System.out.println("3. Show last enrollment");
	            System.out.println("4. Exit");

	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
	            sc.nextLine();

	            switch (choice) {

	                case 1:
	                    System.out.print("Enter learner name: ");
	                    String name = sc.nextLine();
	                    stack.push(name);
	                    System.out.println("Enrolled: " + name);
	                    break;

	                case 2:
	                    if (!stack.isEmpty()) {
	                        System.out.println("Undone: " + stack.pop());
	                    } else {
	                        System.out.println("Nothing to undo.");
	                    }
	                    break;

	                case 3:
	                    if (!stack.isEmpty()) {
	                        System.out.println("Last enrollment: " + stack.peek());
	                    } else {
	                        System.out.println("Nothing to undo.");
	                    }
	                    break;

	                case 4:
	                    System.out.println("Exiting...");
	                    break;

	                default:
	                    System.out.println("Invalid choice");
	            }

	        } while (choice != 4);

	        sc.close();
	    }
	}





