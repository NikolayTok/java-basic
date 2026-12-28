public class EmailNotifier implements Notifier {
	private String emailText;

	public EmailNotifier(String emailText) {
		this.emailText = emailText;
	}

	@Override
	public void send(String email) {
		System.out.println(emailText + "is" + email );
	}
}