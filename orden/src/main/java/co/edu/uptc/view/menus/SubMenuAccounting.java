package co.edu.uptc.view.menus;

import co.edu.uptc.presenter.Presenter;
import co.edu.uptc.view.Constants;
import co.edu.uptc.view.View;
import co.edu.uptc.view.i18n.Messages;

import java.util.List;

public class SubMenuAccounting {

    private final View      view;
    private final Presenter presenter;

    public SubMenuAccounting(View view, Presenter presenter) {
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
        view.showHeader(Messages.get("account.title"));
        view.showOption(1, Constants.ICON_ADD,    Messages.get("account.add"));
        view.showOption(2, Constants.ICON_LIST,   Messages.get("account.pop"));
        view.showOption(3, Constants.ICON_LIST,   Messages.get("account.list"));
        view.showOption(4, Constants.ICON_EXPORT, Messages.get("account.export"));
        view.showSeparator();
        view.showOption(5, Constants.ICON_BACK,   Messages.get("app.back"));
        view.showOption(0, Constants.ICON_EXIT,   Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> addMovement();
            case 2 -> popMovement();
            case 3 -> showMovementList();
            case 4 -> exportCSV();
            case 5 -> {}
            case 0 -> {}
            default -> view.showError(Messages.get("app.option.invalid"));
        }
    }

    private void addMovement() {
        String desc     = view.readText(Messages.get("account.input.desc"));
        int    type     = readMovementType();
        if (type == -1) { view.showError(Messages.get("app.option.invalid")); return; }
        double value    = view.readDouble(Messages.get("account.input.value"));
        String datetime = view.readText(Messages.get("account.input.datetime"));
        showResult(presenter.addMovement(desc, type == 1, value, datetime));
    }

    private void popMovement() {
        String result = presenter.popMovement();
        if (result.startsWith("error.")) {
            view.showError(safeGet(result));
        } else {
            view.showMessage(Messages.get("account.popped"));
            view.showSuccess(result);
        }
    }

    private int readMovementType() {
        view.showMessage(Messages.get("account.input.type"));
        view.showOption(1, Constants.ICON_ACCOUNT, Messages.get("account.type.income"));
        view.showOption(2, Constants.ICON_ACCOUNT, Messages.get("account.type.expense"));
        int choice = view.readInt(Messages.get("app.option.prompt"));
        return (choice == 1 || choice == 2) ? choice : -1;
    }

    private void showMovementList() {
        List<String> lines = presenter.listMovements();
        for (String line : lines) {
            if (line.startsWith("account.list.total:")) {
                String total = line.split(":")[1];
                view.showMessage(Messages.get("account.list.total").replace("{0}", total));
            } else if (line.startsWith("account.list.separator")) {
                view.showSeparator();
            } else if (line.startsWith("error.")) {
                view.showError(safeGet(line));
            } else {
                view.showMessage(resolveMessage(line));
            }
        }
    }

    private void exportCSV() {
        String fileName  = view.readText(Messages.get("csv.filename"));
        showResult(presenter.exportMovementsCSV(fileName));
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