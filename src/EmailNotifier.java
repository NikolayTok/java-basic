public class EmailNotifier implements Notifier {
	private String emailText;

	public EmailNotifier(String emailText) {
		this.emailText = emailText;
	}

	@Override
	public void send(String email) {
		System.out.println("Email to " + email + ": your order is ");
	}

	public void send(String email, double total) {
		System.out.println("Email to " + email + ": your order is " + total);
	}
}