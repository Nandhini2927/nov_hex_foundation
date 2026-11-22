package Day2Assignment;
import java.util.*;
public class LoginValidation {
		Map<String, String> map = new HashMap<>();

	    public LoginValidation() {

	        map.put("nandhu", "nandhu@123");
	        map.put("navii", "navi@456");
	        map.put("babu", "babu@789");

	    }

	    public boolean validate(String username, String password) {

	        if (map.containsKey(username)) {

	            String originalPassword = map.get(username);

	            if (originalPassword.equals(password))
	                return true;
	            else
	                return false;

	        }
	        else
	            return false;

	    }
	}



