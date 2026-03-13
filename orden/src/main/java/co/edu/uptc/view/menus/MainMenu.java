package co.edu.uptc.view.menus;

import co.edu.uptc.view.i18n.Messages;
import co.edu.uptc.view.View;
import co.edu.uptc.view.Constants;

public class MainMenu {

    private final View view = new View();

    public void start() {
        view.showLanguageSelector();

        int option;
        do {
            showMenu();
            option = view.readInt(Messages.get("app.option.prompt"));
            processOption(option);
        } while (option != 0);

        view.showSuccess(Messages.get("app.close"));
    }

    private void showMenu() {
        view.showHeader(Messages.get("menu.main.title"));
        view.showOption(1, Constants.ICON_PERSON,  Messages.get("menu.main.persons"));
        view.showOption(2, Constants.ICON_PRODUCT, Messages.get("menu.main.products"));
        view.showOption(3, Constants.ICON_ACCOUNT, Messages.get("menu.main.account"));
        view.showSeparator();
        view.showOption(0, Constants.ICON_EXIT,    Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> new SubMenuPerson(view).start();
            case 2 -> new SubMenuProduct(view).start();
            case 3 -> new SubMenuAccounting(view).start();
            case 0 -> {}
            default -> view.showError(Messages.get("app.option.invalid"));
        }
    }
}