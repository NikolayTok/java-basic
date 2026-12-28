public class Movie {
	private String title;
	private int year;

	public Movie(String title, int year) {
		if (year < 1888) {
			throw new IllegalArgumentException("No movies in this year");
		}
		this.title = title;
		this.year = year;
	}

	@Override
	public String toString() {
		return "[Movie: " + title + "," + year + "]";
	}

	@Override
	public boolean equals(Object o) {
		if (o instanceof Movie other) {
			return isSame(other);
		}
		return false;
	}

	public boolean isSame(Movie other) {
		return other.year == year && other.title.equals(title);
	}

	public String getTitle() {
		return title;
	}

	public int getYear() {
		return year;
	}
}
