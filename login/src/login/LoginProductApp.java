package login;

	import java.util.Scanner;
	import java.util.regex.Pattern;

	public class LoginProductApp {

	    // Method to validate email format
	    public static boolean isValidEmail(String email) {
	        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
	        Pattern pattern = Pattern.compile(emailRegex);
	        return pattern.matcher(email).matches();
	    }

	    // Method to validate password
	    public static boolean isValidPassword(String password) {
	        return password.length() >= 6;
	    }

	    public static void main(String[] args) {

	        Scanner scanner = new Scanner(System.in);

	        System.out.println("===== LOGIN SYSTEM =====");

	        // Email Input
	        System.out.print("Enter Email: ");
	        String email = scanner.nextLine();

	        if (!isValidEmail(email)) {
	            System.out.println("Invalid email format! Example: abc@gmail.com");
	            return;
	        }

	        // Password Input
	        System.out.print("Enter Password: ");
	        String password = scanner.nextLine();

	        if (!isValidPassword(password)) {
	            System.out.println("Password must contain at least 6 characters!");
	            return;
	        }

	        System.out.println("\nLogin Successful!");
	        System.out.println("\n===== PRODUCT LIST =====");

	        // Product List
	        String[] products = {
	            "1. Laptop - $800",
	            "2. Smartphone - $500",
	            "3. Headphones - $100",
	            "4. Keyboard - $50",
	            "5. Mouse - $25"
	        };

	        for (String product : products) {
	            System.out.println(product);
	        }

	        scanner.close();
	    }
	}


