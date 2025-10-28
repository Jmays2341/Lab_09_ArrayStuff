// SafeInput.java
import java.util.Scanner;

public class SafeInput {

    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    /**
     * @param pipe Scanner object
     * @param prompt Prompt message
     * @return Valid integer input
     */
    public static int getInt(Scanner pipe, String prompt) {
        int value = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.next(); // clear invalid input
            }
            pipe.nextLine(); // clear newline
        } while (!valid);
        return value;
    }

    /**
     * @param pipe Scanner object
     * @param prompt Prompt message
     * @return Valid double input
     */
    public static double getDouble(Scanner pipe, String prompt) {
        double value = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                valid = true;
            } else {
                System.out.println("Invalid input. Please enter a double.");
                pipe.next(); // clear invalid input
            }
            pipe.nextLine(); // clear newline
        } while (!valid);
        return value;
    }

    /**
     * @param pipe Scanner object
     * @param prompt Prompt message
     * @param low Minimum acceptable value
     * @param high Maximum acceptable value
     * @return Valid ranged integer
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int value = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                if (value >= low && value <= high) {
                    valid = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                pipe.next();
            }
            pipe.nextLine();
        } while (!valid);
        return value;
    }

    /**
     * @param pipe Scanner object
     * @param prompt Prompt message
     * @param low Minimum acceptable value
     * @param high Maximum acceptable value
     * @return Valid ranged double
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double value = 0;
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                if (value >= low && value <= high) {
                    valid = true;
                } else {
                    System.out.println("Input out of range.");
                }
            } else {
                System.out.println("Invalid input. Please enter a double.");
                pipe.next();
            }
            pipe.nextLine();
        } while (!valid);
        return value;
    }

    /**
     * @param pipe Scanner object
     * @param prompt Prompt message
     * @return true for Y/y, false for N/n
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String response = "";
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();
            if (response.equalsIgnoreCase("Y")) {
                return true;
            } else if (response.equalsIgnoreCase("N")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter Y or N.");
            }
        } while (!valid);
        return false; // fallback
    }

    /**
     * @param pipe Scanner object
     * @param prompt Prompt message
     * @param regEx Regular expression pattern
     * @return Valid string matching the pattern
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx) {
        String response = "";
        boolean valid = false;
        do {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx)) {
                valid = true;
            } else {
                System.out.println("Input does not match required pattern.");
            }
        } while (!valid);
        return response;
    }
    /**
     * Prints a decorative 3-line header with the message centered.
     *
     * @param msg The message to center in the header
     */
    public static void prettyHeader(String msg) {
        final int totalWidth = 60;
        final int borderWidth = 3;
        int msgWidth = msg.length();
        int spaceWidth = totalWidth - (borderWidth * 2) - msgWidth;

        int leftPadding = spaceWidth / 2;
        int rightPadding = spaceWidth - leftPadding;

        // Top border
        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();

        // Middle line with centered message
        System.out.print("***");
        for (int i = 0; i < leftPadding; i++) {
            System.out.print(" ");
        }
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++) {
            System.out.print(" ");
        }
        System.out.println("***");

        // Bottom border
        for (int i = 0; i < totalWidth; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
