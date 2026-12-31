import java.util.ArrayList;
import java.util.List;

public class Warmup7 {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User("Mykola", 2));
        users.add(new User("Mykola", 212));
        users.add(new User("Mykola", 211));
        users.add(new User("Mykola", 1));

        users.remove(0);
        users.remove(new User("Mykola", 211));
        System.out.println(users.remove(new User("Mykola", 211)));
        printAll(users);

    }

    static void printAll(List<User> users) {
        for(User user : users) {
            System.out.println(user.getName() + ": " + user.getAge() + " is Adult: " + user.isAdult());
        }
    }

    static List<User> findAdults(List<User> users) {
        List<User> adultUsers = new ArrayList<>();
        for(User user : users) {
            if(user.isAdult()) {
                adultUsers.add(user);
            }
        }
        return adultUsers;
    }
}
