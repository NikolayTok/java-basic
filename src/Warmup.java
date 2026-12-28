public class Warmup {
	public static void main(String[] args) {
		String name;
		if (args.length > 0) {
			name = args[0];
		} else {
			name = "Stranger";
		}
		System.out.println("Hello, " + name);
		System.out.println(name == "Stranger");
		System.out.println(name.equals("Stranger"));
	}
}