public class Registration {
	private Notifier notify;

	public Registration(Notifier notify) {
		this.notify = notify;
	}

	public void register(String name) {
		notify.send(name);
	}
}