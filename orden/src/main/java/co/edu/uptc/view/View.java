package co.edu.uptc.view;

import co.edu.uptc.config.AppLogger;
import co.edu.uptc.view.i18n.Messages;

import java.util.Scanner;
import org.apache.logging.log4j.Logger;

public class View {
    private static final Logger logger = AppLogger.get(View.class);
    private final Scanner scanner = new Scanner(System.in);

    public void showMessage(String text) {
        System.out.println(text);
    }

    public void showSuccess(String text) {
        System.out.println(Constants.COLOR_SUCCESS + Constants.ICON_OK + text + Constants.RESET);
    }

    public void showError(String text) {
        System.out.println(Constants.COLOR_ERROR + Constants.ICON_FAIL + text + Constants.RESET);
    }

    public void showHeader(String title) {
        System.out.println();
        System.out.println(Constants.COLOR_BORDER + Constants.LINE + Constants.RESET);
        System.out.println(Constants.COLOR_TITLE  + "   " + title + Constants.RESET);
        System.out.println(Constants.COLOR_BORDER + Constants.LINE + Constants.RESET);
    }

    public void showOption(int number, String icon, String label) {
        System.out.println(
            "  " + Constants.COLOR_NUMBER + number + ". " + Constants.RESET +
            Constants.COLOR_OPTION + icon + "  " + label + Constants.RESET
        );
    }

    public void showSeparator() {
        System.out.println(Constants.COLOR_DIM + Constants.LINE_THIN + Constants.RESET);
    }


    public String readText(String prompt) {
        System.out.print(Constants.COLOR_PROMPT + prompt + Constants.RESET);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    public int readInt(String prompt) {
        try {
            return Integer.parseInt(readText(prompt));
        } catch (NumberFormatException e) {
            logger.warn("Entrada no numérica donde se esperaba entero — valor: '{}'", readText(""));
            showError(Messages.get("error.format"));
            return -1;
        }
    }

    public double readDouble(String prompt) {
        try {
            return Double.parseDouble(readText(prompt).replace(",", "."));
        } catch (NumberFormatException e) {
            logger.warn("Entrada no numérica donde se esperaba decimal — valor ingresado en prompt: '{}'", prompt);
            showError(Messages.get("error.format"));
            return -1;
        }
    }

    public char readChar(String prompt) {
        String input = readText(prompt);
        if (input.isEmpty()) {
            logger.warn("Entrada vacía donde se esperaba un carácter — prompt: '{}'", prompt);
            showError(Messages.get("error.blank"));
            return ' ';
        }
        return Character.toUpperCase(input.charAt(0));
    }

}