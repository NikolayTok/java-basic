public class RegistrationDemo {
	public static void main(String[] args) {
		Registration[] registrations = {
				new Registration(new EmailNotifier("LALAL")),
				new Registration(new SmsNotifier("+ 344 3423 434"))
		};

		for (Registration r : registrations) {
			r.register("Mykola");
		}
	}
}
