import java.util.HashMap;
import java.util.Map;

public class UserMap {
    public static void main(String[] args) {
        Map<String, User> users = new HashMap<>();

        users.put("Dune", new User("Dune", 1965));
        users.put("Dune2", new User("Dune2", 1932424365));
        users.put("Dune3", new User("Dune3", 19655));



        User found = users.get("Dune2");

        if (found != null) {
            System.out.println(found.getName());
        } else {
            System.out.println("Book not found");
        }

    }
}
