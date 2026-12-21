public class Main {
    static String greet(String input) {
        String name = input.strip();
        if (name.isEmpty()) throw new IllegalArgumentException("name required");
        return "Hello " + name;
    }

    public static void main(String[] args) {
        System.out.println(greet("FlowAxis"));
    }
}
