public class Login {
	public static void main(String[] args) {

		if (args.length == 0) {
			System.out.println("No role provided");
		} else if(args[0].equals("admin")) {
			System.out.println("Access granted");
		} else {
			System.out.println("Access denied");
		}
	}
}