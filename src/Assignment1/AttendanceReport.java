package Assignment1;
	import java.util.Scanner;

	public class AttendanceReport {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int[] attendance = new int[10];
	        int[] total = new int[11];

	        System.out.println("Enter attendance for 10 days:");

	        for (int i = 0; i < 10; i++) {
	            attendance[i] = sc.nextInt();
	        }

	        // Calculate running total
	        for (int i = 0; i < 10; i++) {
	            total[i + 1] = total[i] + attendance[i];
	        }

	        // Total attendance from day 3 to day 7
	        int start = 3;
	        int end = 7;

	        if (start >= 1 && end <= 10 && start <= end) {
	            int sum = total[end] - total[start - 1];
	            System.out.println("Attendance from day 3 to day 7: " + sum);
	        } else {
	            System.out.println("Invalid range");
	        }

	        // Find highest attendance
	        int max = attendance[0];
	        int day = 1;

	        for (int i = 1; i < 10; i++) {
	            if (attendance[i] > max) {
	                max = attendance[i];
	                day = i + 1;
	            }
	        }

	        System.out.println("Highest attendance: " + max);
	        System.out.println("Day: " + day);

	        sc.close();
	    }
	}




