public class UserDemo {
	public static void main(String[] args) {
		User user1 = new User("Mykola", 29);
		User user2 = new User("Iryna", 15);
		User user3 = new User("Mykola", 29);

		System.out.println(user1 == user3);
		System.out.println(user1.equals(user3));
		System.out.println(user2);

	}
}