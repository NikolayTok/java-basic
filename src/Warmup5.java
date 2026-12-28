public class Warmup5 {
    public static void main(String[] args) {
        if (args.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        Size size = Size.valueOf(args[0].toUpperCase());

        String msg = switch (size) {
            case MEDIUM -> "1";
            case SMALL  -> "2";
            case LARGE  -> "3";
        };

        System.out.println(msg);
    }
}
