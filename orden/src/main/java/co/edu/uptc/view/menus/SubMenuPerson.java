package co.edu.uptc.view.menus;

import co.edu.uptc.view.Constants;
import co.edu.uptc.view.View;
import co.edu.uptc.view.i18n.Messages;

public class SubMenuPerson {

    private final View view;

    public SubMenuPerson(View view) {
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
        view.showHeader(Messages.get("person.title"));
        view.showOption(1, Constants.ICON_ADD,    Messages.get("person.add"));
        view.showOption(2, Constants.ICON_LIST,   Messages.get("person.list"));
        view.showOption(3, Constants.ICON_EXPORT, Messages.get("person.export"));
        view.showSeparator();
        view.showOption(4, Constants.ICON_BACK,   Messages.get("app.back"));
        view.showOption(0, Constants.ICON_EXIT,   Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> addPerson();
            case 2 -> showPersonList();
            case 3 -> exportCSV();
            case 4 -> backMainMenu();
            case 0 -> {}
            default -> view.showError(Messages.get("app.option.invalid"));
        }
    }

    private void addPerson() {
        float  id        = (float) view.readDouble(Messages.get("person.input.id"));
        String name      = view.readText(Messages.get("person.input.name"));
        String lastName  = view.readText(Messages.get("person.input.lastname"));
        char   gender    = view.readChar(Messages.get("person.input.gender"));
        String birthdate = view.readText(Messages.get("person.input.birthdate"));
        // TODO: controller.addPerson(id, name, lastName, gender, birthdate);
        view.showSuccess(Messages.get("person.added"));
    }

    private void showPersonList() {
        // TODO: controller.getPersonList() → mostrar resultados
        view.showMessage(Messages.get("error.empty.list"));
    }

    private void exportCSV() {
        String fileName = view.readText(Messages.get("csv.filename"));
        // TODO: controller.exportPersonsCSV(fileName);
        view.showSuccess(Messages.get("csv.success"));
    }

    private void backMainMenu() {}
}