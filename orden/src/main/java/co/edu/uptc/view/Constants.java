package co.edu.uptc.view;

public class Constants {

    private Constants() {}
    public static final String RESET          = "\u001B[0m";
    public static final String RED            = "\u001B[31m";
    public static final String GREEN          = "\u001B[32m";
    public static final String YELLOW         = "\u001B[33m";
    public static final String CYAN           = "\u001B[36m";
    public static final String BRIGHT_WHITE   = "\u001B[97m";
    public static final String BRIGHT_GREEN   = "\u001B[92m";
    public static final String BRIGHT_RED     = "\u001B[91m";
    public static final String BRIGHT_YELLOW  = "\u001B[93m";
    public static final String BRIGHT_CYAN    = "\u001B[96m";

    public static final String BOLD           = "\u001B[1m";
    public static final String DIM            = "\u001B[2m";

    public static final String COLOR_TITLE    = BOLD + BRIGHT_CYAN;
    public static final String COLOR_BORDER   = CYAN;
    public static final String COLOR_NUMBER   = BOLD + YELLOW;
    public static final String COLOR_OPTION   = BRIGHT_WHITE;
    public static final String COLOR_PROMPT   = BRIGHT_YELLOW;
    public static final String COLOR_SUCCESS  = BOLD + BRIGHT_GREEN;
    public static final String COLOR_ERROR    = BOLD + BRIGHT_RED;
    public static final String COLOR_DIM      = DIM + CYAN;

    public static final String LINE           = "══════════════════════════════════════════════════";
    public static final String LINE_THIN      = "──────────────────────────────────────────────────";

    public static final String ICON_PERSON   = "[P]";
    public static final String ICON_PRODUCT  = "[R]";
    public static final String ICON_ACCOUNT  = "[C]";
    public static final String ICON_ADD      = "+";
    public static final String ICON_LIST     = "=";
    public static final String ICON_EXPORT   = ">";
    public static final String ICON_BACK     = "<";
    public static final String ICON_EXIT     = "x";
    public static final String ICON_OK       = "OK ";
    public static final String ICON_FAIL     = "!! ";
    public static final String ICON_LANG     = "[L]";

    public static final int NAME_MIN_LENGTH = 2;
    public static final int NAME_MAX_LENGTH = 30;

    public static final double MAX_PRICE = 9_999_999.99;
}