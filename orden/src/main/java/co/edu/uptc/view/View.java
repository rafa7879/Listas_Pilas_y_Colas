package co.edu.uptc.view;

import co.edu.uptc.view.i18n.Language;
import co.edu.uptc.view.i18n.Messages;

import java.util.Scanner;

public class View {

    private final Scanner scanner = new Scanner(System.in);

    // ── Impresión ─────────────────────────────────────────────────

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

    // ── Entrada ───────────────────────────────────────────────────

    public String readText(String prompt) {
        System.out.print(Constants.COLOR_PROMPT + prompt + Constants.RESET);
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "";
    }

    public int readInt(String prompt) {
        try {
            return Integer.parseInt(readText(prompt));
        } catch (NumberFormatException e) {
            showError(Messages.get("error.format"));
            return -1;
        }
    }

    public double readDouble(String prompt) {
        try {
            return Double.parseDouble(readText(prompt).replace(",", "."));
        } catch (NumberFormatException e) {
            showError(Messages.get("error.format"));
            return -1;
        }
    }

    public char readChar(String prompt) {
        String input = readText(prompt);
        if (input.isEmpty()) {
            showError(Messages.get("error.blank"));
            return ' ';
        }
        return Character.toUpperCase(input.charAt(0));
    }

    // ── Selector de idioma ────────────────────────────────────────

    public void showLanguageSelector() {
        System.out.println();
        System.out.println(Constants.COLOR_BORDER + Constants.LINE + Constants.RESET);
        System.out.println(Constants.COLOR_TITLE + "   " + Constants.ICON_LANG + "  " + Messages.get("lang.title") + Constants.RESET);
        System.out.println(Constants.COLOR_BORDER + Constants.LINE + Constants.RESET);
        showOption(1, "ES", Messages.get("lang.spanish"));
        showOption(2, "EN", Messages.get("lang.english"));
        showOption(3, "FR", Messages.get("lang.french"));
        showSeparator();

        int choice = readInt(Messages.get("app.option.prompt"));
        switch (choice) {
            case 1 -> Messages.setLanguage(Language.SPANISH);
            case 2 -> Messages.setLanguage(Language.ENGLISH);
            case 3 -> Messages.setLanguage(Language.FRENCH);
            default -> Messages.setLanguage(Language.SPANISH);
        }
        System.out.println();
    }
}