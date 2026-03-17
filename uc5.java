public class HelloApp {
    public static void main(String[] args) {

        String names = "";

        // Check if arguments were provided
        if (args.length == 0) {
            names = "World";
        } else {
            // Enhanced for loop to iterate through names
            for (String name : args) {
                if (!names.isEmpty()) {
                    names += ", ";
                }
                names += name;
            }
        }

        System.out.println("Hello, " + names + "!");
    }
}