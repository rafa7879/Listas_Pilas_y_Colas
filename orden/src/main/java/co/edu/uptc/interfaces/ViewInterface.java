package co.edu.uptc.interfaces;

public interface ViewInterface {

    void showMessage(String text);
    void showSuccess(String text);
    void showError(String text);

    String readText(String prompt);
    int    readInt(String prompt);
    double readDouble(String prompt);
    char   readChar(String prompt);
}