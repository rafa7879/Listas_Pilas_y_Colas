package co.edu.uptc.view.menus;

import co.edu.uptc.view.Constants;
import co.edu.uptc.view.View;
import co.edu.uptc.view.i18n.Messages;
import co.edu.uptc.presenter.Presenter;
import java.util.List;

public class SubMenuPerson {

    private final View      view;
    private final Presenter presenter;

    public SubMenuPerson(View view, Presenter presenter) {
        this.view      = view;
        this.presenter = presenter;
    }

    public void start() {
        int option;
        do {
            showMenu();
            option = view.readInt(Messages.get("app.option.prompt"));
            processOption(option);
        } while (option != 5 && option != 0);
    }

    private void showMenu() {
        view.showHeader(Messages.get("person.title"));
        view.showOption(1, Constants.ICON_ADD,    Messages.get("person.add"));
        view.showOption(2, Constants.ICON_LIST,   Messages.get("person.dequeue"));
        view.showOption(3, Constants.ICON_LIST,   Messages.get("person.list"));
        view.showOption(4, Constants.ICON_EXPORT, Messages.get("person.export"));
        view.showSeparator();
        view.showOption(5, Constants.ICON_BACK,   Messages.get("app.back"));
        view.showOption(0, Constants.ICON_EXIT,   Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> addPerson();
            case 2 -> dequeuePerson();
            case 3 -> showPersonList();
            case 4 -> exportCSV();
            case 5 -> {}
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
        showResult(presenter.addPerson(id, name, lastName, gender, birthdate));
    }

    private void dequeuePerson() {
        String result = presenter.dequeuePerson();
        if (result.startsWith("error.")) {
            view.showError(safeGet(result));
        } else {
            view.showMessage(Messages.get("person.dequeued"));
            view.showSuccess(result);
        }
    }


    private void showPersonList() {
        List<String> lines = presenter.listPersons();
        for (String line : lines) {
            dispatchLine(line);
        }
    }

    private void dispatchLine(String line) {
        if (line.startsWith("person.list.page:")) {
            showPagePrompt(line);
        } else if (line.startsWith("person.list.total:")) {
            showListTotal(line);
        } else if (line.startsWith("error.")) {
            view.showError(safeGet(line));
        } else {
            view.showMessage(resolveMessage(line));
        }
    }


    private void showPagePrompt(String line) {
        String[] parts = line.split(":");
        String prompt = Messages.get("person.list.page.prompt")
            .replace("{0}", parts[1])
            .replace("{1}", parts[2]);
        view.showMessage(prompt);
        view.readText("");
    }
    private void showListTotal(String line) {
        String total = line.split(":")[1];
        view.showMessage(Messages.get("person.list.total").replace("{0}", total));
    }


    private void exportCSV() {
        String fileName = view.readText(Messages.get("csv.filename"));
        showResult(presenter.exportPersonsCSV(fileName));
    }


    private void showResult(String key) {
        if (key.startsWith("error.")) {
            view.showError(safeGet(key));
        } else {
            view.showSuccess(safeGet(key));
        }
    }

    private String resolveMessage(String keyOrText) {
        try { return Messages.get(keyOrText); }
        catch (Exception e) { return keyOrText; }
    }

    private String safeGet(String key) {
        try { return Messages.get(key); }
        catch (Exception e) { return key; }
    }
}