package driver;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;

import appDomain.ErrorTracker;

/**
 * Runs the error tracker on the log file given on the command line and prints
 * the chosen report to the console or to a file.
 */
public class Driver {

	/**
	 * Processes the given log file and prints the chosen report.
	 *
	 * @param args the log file, the report option, and an optional output file
	 */
	public static void main(String[] args) {

		// Must have the input file and an option, plus the optional -f
		if (args.length < 2 || args.length > 3) {
			System.err.println("ERROR: Please provide a log file and an option (-pf, -pl or -po)");
			return;
		}

		String inputFile = args[0];
		String option = args[1].toLowerCase();

		// Only the three report options are allowed
		if (!option.equals("-pf") && !option.equals("-pl") && !option.equals("-po")) {
			System.err.println("ERROR: " + args[1] + " is not a valid option. Please use -pf, -pl or -po");
			return;
		}

		// Output file stays null when the report should print to the console
		String outputFile = null;
		if (args.length == 3) {
			if (!args[2].toLowerCase().startsWith("-f") || args[2].length() <= 2) {
				System.err.println("ERROR: Missing a file name after -f");
				return;
			}
			outputFile = args[2].substring(2);
		}

		// Stop early if the log file is missing so the repository is not touched
		if (!new File(inputFile).isFile()) {
			System.err.println("ERROR: Input file \"" + inputFile + "\" was not found");
			return;
		}

		// The constructor restores repository.ser if it exists
		ErrorTracker tracker = new ErrorTracker();

		// Scan the log file into the tree, then save the tree to repository.ser
		tracker.processErrors(inputFile);

		// Print the report to the console, or to the file if -f was given
		if (outputFile == null) {
			printReport(tracker, option);
		} else {
			PrintStream console = System.out;
			try (PrintStream fileOut = new PrintStream(outputFile)) {
				// The print methods use System.out, so point it at the file for now
				System.setOut(fileOut);
				printReport(tracker, option);
			} catch (FileNotFoundException e) {
				System.err.println("ERROR: Could not write to \"" + outputFile + "\"");
				return;
			} finally {
				// Always give the console back
				System.setOut(console);
			}
			System.out.println("Report written to " + outputFile);
		}
	}

	/**
	 * A function to call the print method that matches the report option.
	 *
	 * @param tracker the error tracker holding the error codes
	 * @param option  the report option (-pf, -pl or -po)
	 */
	private static void printReport(ErrorTracker tracker, String option) {
		switch (option) {
		case "-pf":
			tracker.printInorder();
			break;
		case "-pl":
			tracker.printPreorder();
			break;
		case "-po":
			tracker.printPostorder();
			break;
		}
	}
}
