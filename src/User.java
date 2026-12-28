public class User {
	private String name;
	private int age;

	public User(String name, int age) {
		if (age < 0) {
			throw new IllegalArgumentException("wrong age: " + age);
		}
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "User{name=" + name + ", age=" + age + "}";
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof User other) {
			return isSame(other);
		} else {
			return false;
		}
	}

	public boolean isSame(User other) {
		return other.age == age && other.name.equals(name);
	}

	public boolean isAdult() {
		return age >= 18;
	}

	public int getAge() {
		return age;
	}

	public String getName() {
		return name;
	}
}