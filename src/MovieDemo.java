public class MovieDemo {
	public static void main(String[] args) {
		Movie movie1 = new Movie("Alien", 1979);
		Movie movie2 = new Movie("Alien", 1979);
		Movie movie3 = new Movie("Alieыыыыn", 1979);

		System.out.println(movie1);
		System.out.println(movie3.equals(movie1));
	}
}
