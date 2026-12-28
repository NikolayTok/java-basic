public class PersonDemo {
	public static void main(String[] args) {
		Person person1 = new Person("Iryna", 15);
		Person person2 = new Person("Iryna", 15);

		System.out.println(person1 == person2);
		System.out.println(person1.equals(person2));
		System.out.println(person2);

	}
}