public class RoleDemo {
	public static void main(String[] args) {
		if (args.length == 0) {
			return;
		}
		Role role = Role.valueOf(args[0].toUpperCase());

		String message = switch (role) {
			case ADMIN -> "Access granted";
			case USER -> "Access granted to user";
			case GUEST -> "Access denied";
		};

		System.out.println(message);
	}
}
