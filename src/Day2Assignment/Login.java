package Day2Assignment;
	import java.util.Scanner;

	public class Login {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	  

	        System.out.println(" enter your Username: ");
	        String username = sc.next();

	        System.out.println(" enter your Password: ");
	        String password = sc.next();

	        LoginValidation  log = new LoginValidation();

	        boolean isValid = log.validate(username, password);

	        if (isValid) {
	            System.out.println("Welcome " + username);
	            System.out.println("Now you can access the system");
	        }
	        else {
	            System.out.println("Invalid Credentials..");
	       
	        }

	       

	        sc.close();
	    }
	}

			

