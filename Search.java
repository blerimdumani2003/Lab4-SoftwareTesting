import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Simple string search tool.
 *
 * Usage:
 *   1) From the command line:   java Search <pattern> <file>
 *   2) Interactive mode:        java Search
 *      then type commands like: search cat demo.txt
 *      (type "exit" or "quit" to stop)
 *
 * Prints every line in <file> that contains <pattern>, prefixed by its line number.
 */
public class Search {

    public static void main(String[] args) {
        if (args.length == 2) {
            // Run once using command-line arguments
            searchFile(args[0], args[1]);
        } else if (args.length == 0) {
            // Interactive mode: read "search <pattern> <file>" commands
            runInteractive();
        } else {
            printUsage();
            System.exit(1);
        }
    }

    /** Reads commands from standard input until "exit"/"quit" or end of input. */
    private static void runInteractive() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a command: search <pattern> <file>  (or 'exit' to quit)");
        while (true) {
            System.out.print("> ");
            if (!in.hasNextLine()) {
                break;
            }
            String line = in.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("quit")) {
                break;
            }
            handleCommand(line);
        }
        in.close();
    }

    /** Parses one command line of the form "search <pattern> <file>". */
    private static void handleCommand(String command) {
        String[] parts = command.split("\\s+");
        if (parts.length != 3 || !parts[0].equals("search")) {
            printUsage();
            return;
        }
        searchFile(parts[1], parts[2]);
    }

    /** Prints all lines in the given file that contain the pattern. */
    static void searchFile(String pattern, String fileName) {
        int lineNumber = 0;
        int matches = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.contains(pattern)) {
                    System.out.println(lineNumber + ": " + line);
                    matches++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error: could not read file '" + fileName + "' (" + e.getMessage() + ")");
            return;
        }

        if (matches == 0) {
            System.out.println("No lines containing \"" + pattern + "\" found in " + fileName);
        }
    }

    private static void printUsage() {
        System.err.println("Usage: search <pattern> <file>");
    }
}
