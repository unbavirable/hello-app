public class HelloApp UC4{

    public static void main(String[] args) {

        String name;

        // If arguments are provided
        if (args.length > 0) {
            StringBuilder nameBuilder = new StringBuilder();

            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);

                // Add comma and space except for last element
                if (i < args.length - 1) {
                    nameBuilder.append(", ");
                }
            }

            name = nameBuilder.toString();

        } else {
            // Default value
            name = "World";
        }

        System.out.println("Hello, " + name + "!");
    }
}