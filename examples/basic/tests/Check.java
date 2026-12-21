public class Check {
    public static void main(String[] args) {
        if (!"Hello Ada".equals(Main.greet(" Ada "))) throw new AssertionError("greeting");
        try {
            Main.greet(" ");
            throw new AssertionError("blank input accepted");
        } catch (IllegalArgumentException expected) {
            System.out.println("Both cases passed");
        }
    }
}
