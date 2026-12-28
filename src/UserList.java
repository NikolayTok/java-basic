public class UserList {
	public static void main(String[] args) {
		User[] users = {
			new User("Kolya", 27),
			new User("Ira", 2),
			new User("Max", 18),
			new User("Popa", 92),
		};
		printAll(users);
		System.out.println("count adults:" + countAdults(users));
		System.out.println("older user:" + findOldest(users).getName());
	}

	static void printAll(User[] users) {
		for (User user : users) {
			System.out.println(user.getName() + ": " + user.getAge() + " is Adult: " + user.isAdult());
		}
	}

	static int countAdults(User[] users) {
		int adultsTotal = 0;
		for (User user : users) {
			if (user.isAdult()) {
				adultsTotal++;
			}
		}
		return adultsTotal;
	}

	static User findOldest(User[] users) {
		if (users.length == 0) {
			throw new IllegalArgumentException("Array is empty");
		}
		User oldestUser = users[0];
		for (User user : users) {
			if (oldestUser.getAge() < user.getAge()) {
				oldestUser = user;
			}
		}
		return oldestUser;
	}
}
