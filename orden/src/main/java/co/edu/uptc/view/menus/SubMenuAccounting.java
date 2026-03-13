package co.edu.uptc.view.menus;

import co.edu.uptc.view.Constants;
import co.edu.uptc.view.View;
import co.edu.uptc.view.i18n.Messages;

public class SubMenuAccounting {

    private final View view;

    public SubMenuAccounting(View view) {
        this.view = view;
    }

    public void start() {
        int option;
        do {
            showMenu();
            option = view.readInt(Messages.get("app.option.prompt"));
            processOption(option);
        } while (option != 4 && option != 0);
    }

    private void showMenu() {
        view.showHeader(Messages.get("account.title"));
        view.showOption(1, Constants.ICON_ADD,    Messages.get("account.add"));
        view.showOption(2, Constants.ICON_LIST,   Messages.get("account.list"));
        view.showOption(3, Constants.ICON_EXPORT, Messages.get("account.export"));
        view.showSeparator();
        view.showOption(4, Constants.ICON_BACK,   Messages.get("app.back"));
        view.showOption(0, Constants.ICON_EXIT,   Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> addMovement();
            case 2 -> showMovementList();
            case 3 -> exportCSV();
            case 4 -> backMainMenu();
            case 0 -> {}
            default -> view.showError(Messages.get("app.option.invalid"));
        }
    }

    private void addMovement() {
        String desc  = view.readText(Messages.get("account.input.desc"));
        int    type  = view.readInt(Messages.get("account.input.type"));   // 1=ingreso, 2=egreso
        double value = view.readDouble(Messages.get("account.input.value"));
        String date  = view.readText(Messages.get("account.input.date"));
        // TODO: controller.addMovement(desc, type == 1, value, date);
        view.showSuccess(Messages.get("account.added"));
    }

    private void showMovementList() {
        // TODO: controller.getMovementList() → mostrar resultados
        view.showMessage(Messages.get("error.empty.list"));
    }

    private void exportCSV() {
        String fileName = view.readText(Messages.get("csv.filename"));
        // TODO: controller.exportMovementsCSV(fileName);
        view.showSuccess(Messages.get("csv.success"));
    }

    private void backMainMenu() {}
}