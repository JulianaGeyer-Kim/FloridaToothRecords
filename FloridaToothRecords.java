import java.util.Scanner;
/**
 * FloridaToothRecords is designed to keep track of dental records of family members in Florida.
 * It allows users to input the number and type of teeth (incisors, bicuspids, or missing) for
 * each family member, print the data, extract teeth, and calculate root canal
 * indices using a quadratic formula-inspired method.
 *
 * @author Juliana
 *
 */


public class FloridaToothRecords {

    // Scanner object to handle keyboard input
    private static final Scanner keyboard = new Scanner(System.in);

    /**
     * Entry point of the FloridaToothRecords program. Guides the user through:
     * <ol>
     *   <li>Initializing the program and greeting the user</li>
     *   <li>Prompting for family size and validating input</li>
     *   <li>Collecting dental data for each family member</li>
     *   <li>Providing a menu for printing records, extracting teeth, or calculating root canals</li>
     *   <li>Exiting the program gracefully</li>
     * </ol>
     *
     * @param args Command-line arguments (unused in this program)
     */
    public static void main(String[] args) {

        // 1. Initialize Program & user greeting
        System.out.println("Welcome to the Floridian Tooth Records");
        System.out.println("--------------------------------------");

        // 2. Get Family Size
        int familySize;
        System.out.print("Please enter number of people in the family : ");
        familySize = keyboard.nextInt();
        keyboard.nextLine();
        while (familySize < 1 || familySize > 6) {
            System.out.print("Invalid number of people, try again         : ");
            familySize = keyboard.nextInt();
            keyboard.nextLine();
        }

        // Create arrays to store data
        String[] names = new String[familySize];
        char[][][] teeth = new char[familySize][2][8];
        int[][] originalLengths = new int[familySize][2];

        // 3. Get Family Data
        for (int index = 0; index < familySize; index++) {
            // Get name
            System.out.print("Please enter the name for family member " + (index + 1) + "   : ");
            names[index] = keyboard.nextLine();

            // Get upper teeth
            String upperTeeth;
            System.out.print("Please enter the uppers for " + names[index] + "       : ");
            do {
                upperTeeth = keyboard.nextLine().toUpperCase();
                if (!isValidTeethString(upperTeeth)) {
                    if (upperTeeth.length() > 8) {
                        System.out.print("Too many teeth, try again                   : ");
                    } else {
                        System.out.print("Invalid teeth types, try again              : ");
                    }
                }
            } while (!isValidTeethString(upperTeeth));

            originalLengths[index][0] = upperTeeth.length();

            // Store upper teeth
            for (int j = 0; j < 8; j++) {
                if (j < upperTeeth.length()) {
                    teeth[index][0][j] = upperTeeth.charAt(j);
                } else {
                    teeth[index][0][j] = 'M';
                }
            }

            // Get lower teeth
            String lowerTeeth;
            System.out.print("Please enter the lowers for " + names[index] + "       : ");
            do {
                lowerTeeth = keyboard.nextLine().toUpperCase();
                if (!isValidTeethString(lowerTeeth)) {
                    if (lowerTeeth.length() > 8) {
                        System.out.print("Too many teeth, try again                   : ");
                    } else {
                        System.out.print("Invalid teeth types, try again              : ");
                    }
                }
            } while (!isValidTeethString(lowerTeeth));

            originalLengths[index][1] = lowerTeeth.length();

            // Store lower teeth
            for (int j = 0; j < 8; j++) {
                if (j < lowerTeeth.length()) {
                    teeth[index][1][j] = lowerTeeth.charAt(j);
                } else {
                    teeth[index][1][j] = 'M';
                }
            }
        }

        // 4. Process Menu
        char choice;

        do {
            /**
             * Menu Options:
             * <ul>
             *   <li>(P) Print all family members' teeth</li>
             *   <li>(E) Extract a specific tooth for a family member</li>
             *   <li>(R) Calculate root canal indices</li>
             *   <li>(X) Exit the program</li>
             * </ul>
             */
            System.out.print("\n(P)rint, (E)xtract, (R)oot, e(X)it          : ");
            String input = keyboard.nextLine();
            if (input.length() == 0) {
                choice = '\0';
            } else {
                choice = input.toUpperCase().charAt(0);
            }

            while (choice != 'P' && choice != 'E' && choice != 'R' && choice != 'X') {
                System.out.print("Invalid menu option, try again              : ");
                String retry = keyboard.nextLine();
                if (retry.length() > 0) {
                    choice = Character.toUpperCase(retry.charAt(0));
                } else {
                    choice = '\0';
                }
            }

            // Print option
            if (choice == 'P') {
                System.out.println();
                for (int i = 0; i < familySize; i++) {
                    System.out.println(names[i]);
                    System.out.print("  Uppers:  ");
                    for (int j = 0; j < originalLengths[i][0]; j++) {
                        System.out.print((j + 1) + ":" + teeth[i][0][j] + "  ");
                    }
                    System.out.print("\n  Lowers:  ");
                    for (int j = 0; j < originalLengths[i][1]; j++) {
                        System.out.print((j + 1) + ":" + teeth[i][1][j] + "  ");
                    }
                    System.out.println();
                }
            }

            // Extract option
            if (choice == 'E') {
                int memberIndex = -1;
                char layer = '\0';
                int toothNum = 0;
                boolean validMember = false;
                boolean validLayer = false;
                boolean validTooth = false;

                // Get family member
                String name;
                System.out.print("Which family member                         : ");
                name = keyboard.nextLine();
                for (int i = 0; i < familySize; i++) {
                    if (names[i].equalsIgnoreCase(name)) {
                        memberIndex = i;
                        validMember = true;
                        break;
                    }
                }
                while (!validMember) {
                    System.out.print("Invalid family member, try again            : ");
                    name = keyboard.nextLine();
                    for (int i = 0; i < familySize; i++) {
                        if (names[i].equalsIgnoreCase(name)) {
                            memberIndex = i;
                            validMember = true;
                            break;
                        }
                    }
                }

                // Get layer
                System.out.print("Which tooth layer (U)pper or (L)ower        : ");
                String layerInput = keyboard.nextLine();
                if (layerInput.length() > 0) {
                    layer = layerInput.toUpperCase().charAt(0);
                    if (layer == 'U' || layer == 'L') {
                        validLayer = true;
                    }
                }
                while (!validLayer) {
                    System.out.print("Invalid layer, try again                    : ");
                    layerInput = keyboard.nextLine();
                    if (layerInput.length() > 0) {
                        layer = layerInput.toUpperCase().charAt(0);
                        if (layer == 'U' || layer == 'L') {
                            validLayer = true;
                        }
                    }
                }

                int layerIndex = (layer == 'U') ? 0 : 1;
                System.out.print("Which tooth number                          : ");
                String toothInput = keyboard.nextLine();
                toothNum = parseToothNumber(toothInput);

                while (toothNum == -1) {
                    System.out.print("Invalid tooth number, try again             : ");
                    toothInput = keyboard.nextLine();
                    toothNum = parseToothNumber(toothInput);
                }

                // Check if tooth is missing
                while (teeth[memberIndex][layerIndex][toothNum - 1] == 'M') {
                    System.out.print("Missing tooth, try again                    : ");
                    toothInput = keyboard.nextLine();
                    toothNum = parseToothNumber(toothInput);
                    if (toothNum == -1) {
                        continue;
                    }
                }

                // Extract the tooth
                teeth[memberIndex][layerIndex][toothNum - 1] = 'M';
            }

            // Root option
            if (choice == 'R') {
                int countI = 0, countB = 0, countM = 0;
                for (int i = 0; i < familySize; i++) {
                    for (int j = 0; j < 2; j++) {
                        for (int k = 0; k < originalLengths[i][j]; k++) { // fixed: count only actual teeth
                            if (teeth[i][j][k] == 'I') {
                                countI++;
                            } else if (teeth[i][j][k] == 'B') {
                                countB++;
                            } else if (teeth[i][j][k] == 'M') {
                                countM++;
                            }
                        }
                    }
                }
                //This calculates root canal indices using the quadratic formula
                if (countI == 0) {
                    System.out.println("No root canals possible (I = 0)");
                } else {
                    /*
                    Calculates the discriminant below to see if real roots exist-tells us how many real solutions the equation has
                    If zero or positive: real roots exist
                    If negative: no real roots
                    discriminant = b² - 4(a)(c), a = countI, c = countM
                    */
                    double discriminant = countB * countB + 4.0 * countI * countM;
                    if (discriminant < 0) {
                        System.out.println("No real root canals");
                    } else {
                        //Applies quadratic formula Ix2 + Bx - M
                        //Shows the quadratic formula, solved for x, x = (-b ± √(b² - 4ac)) / 2a
                        double root1 = (-countB + Math.sqrt(discriminant)) / (2.0 * countI);
                        double root2 = (-countB - Math.sqrt(discriminant)) / (2.0 * countI);
                        System.out.printf("One root canal at     %.2f\n", root1);
                        System.out.printf("Another root canal at %.2f\n", root2);
                    }
                }
            }

        } while (choice != 'X');

        // 5. Display Exit Message
        System.out.println("\nExiting the Floridian Tooth Records :-)");

        keyboard.close();
    }

    // Helper method to validate teeth string
    /**
     * Validates a string representing teeth for a family member.
     * Valid teeth are 'I' (incisors), 'B' (bicuspids), or 'M' (missing).
     * The string can't go over 8 characters.
     *
     * @param teeth the string representing teeth
     * @return true if the string is valid; false otherwise
     */
    private static boolean isValidTeethString(String teeth) {
        if (teeth.length() > 8) {
            return false;
        }
        for (char c : teeth.toCharArray()) {
            if (c != 'I' && c != 'B' && c != 'M') {
                return false;
            }
        }
        return true;
    }

    // Helper method to parse tooth number
    /**
     * Parses a tooth number input from the user. Acceptable numbers are 1 through 8.
     *
     * @param input the user's input string
     * @return the parsed tooth number if valid; -1 if invalid
     */
    private static int parseToothNumber(String input) {
        try {
            int num = Integer.parseInt(input);
            if (num >= 1 && num <= 8) {
                return num;
            }
        } catch (NumberFormatException e) {
            return -1;
        }
        return -1;
    }

}

