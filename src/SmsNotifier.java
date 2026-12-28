public class SmsNotifier implements Notifier {
	private String phone;

	public SmsNotifier(String phone) {
		this.phone = phone;
	}

	@Override
	public void send(String sms) {
		System.out.println("SMS to " + phone + ": " + sms );
	}
}