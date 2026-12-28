public class NotifierDemo {
	public static void main(String[] args) {
		Notifier[] notifier = {new EmailNotifier("Popa"), new SmsNotifier("+123 3424 324")
		};
		for(Notifier n : notifier){
			n.send("hello man");
		}
	}
}
