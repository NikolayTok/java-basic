import java.util.ArrayList;
import java.util.List;

public class UserListV2 {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User("Kolya", 27));
        users.add(new User("Kolya2", 8));
        users.add(new User("Kolya2", 22));
        users.add(new User("Kolya2", 58));
        users.add(new User("Kolya2", 78));

        printAll(findAdults(users));
    }

    static void printAll(List<User> users) {
        for(User user : users) {
            System.out.println(user.getName() + ": " + user.getAge() + " is Adult: " + user.isAdult());
        }
    }

    static List<User> findAdults(List<User> users) {
        if (users.isEmpty()) {
            throw new IllegalArgumentException("List is empty");
        }

        List<User> adultUsers = new ArrayList<>();
        for (User user : users) {
            if (user.isAdult()) {
                adultUsers.add(user);

            }
        }
        return adultUsers;
    }
}
