public class Login2 {
	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("Usage: java Login2 <role>");
		} else if (args[0].equals("admin")) {
			System.out.println("Welcome, admin");
		} else {
			System.out.println("Access denied");
		}
	}
}