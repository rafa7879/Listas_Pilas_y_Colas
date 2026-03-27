package co.edu.uptc.view.menus;

import co.edu.uptc.pojo.MeasurementUnit;
import co.edu.uptc.presenter.Presenter;
import co.edu.uptc.util.TextValidator;
import co.edu.uptc.view.Constants;
import co.edu.uptc.view.View;
import co.edu.uptc.view.i18n.Messages;

import java.util.List;

public class SubMenuProduct {

    private final View      view;
    private final Presenter presenter;

    public SubMenuProduct(View view, Presenter presenter) {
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
        view.showHeader(Messages.get("product.title"));
        view.showOption(1, Constants.ICON_ADD,    Messages.get("product.add"));
        view.showOption(2, Constants.ICON_LIST,   Messages.get("product.remove"));
        view.showOption(3, Constants.ICON_LIST,   Messages.get("product.list"));
        view.showOption(4, Constants.ICON_EXPORT, Messages.get("product.export"));
        view.showSeparator();
        view.showOption(5, Constants.ICON_BACK,   Messages.get("app.back"));
        view.showOption(0, Constants.ICON_EXIT,   Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> addProduct();
            case 2 -> removeProduct();
            case 3 -> showProductList();
            case 4 -> exportCSV();
            case 5 -> {}
            case 0 -> {}
            default -> view.showError(Messages.get("app.option.invalid"));
        }
    }

    private void addProduct() {
        float           id    = (float) view.readDouble(Messages.get("product.input.id"));
        String          desc  = readProductDescription();
        double          price = view.readDouble(Messages.get("product.input.price"));
        MeasurementUnit unit  = readMeasurementUnit();
        if (unit == null) { view.showError(Messages.get("app.option.invalid")); return; }
        showResult(presenter.addProduct(id, desc, price, unit));
    }

    private void removeProduct() {
        String result = presenter.popProduct();
        if (result.startsWith("error.")) {
            view.showError(safeGet(result));
        } else if (result.startsWith("product.removed:")) {
            String removed = result.substring("product.removed:".length());
            view.showMessage(Messages.get("product.removed.show"));
            view.showSuccess(removed);
        } else {
            view.showSuccess(safeGet(result));
        }
    }

    private String readProductDescription() {
        int    caseMode = readCaseMode();
        String desc     = view.readText(Messages.get("product.input.desc"));
        return TextValidator.applyCase(desc, caseMode);
    }

    private int readCaseMode() {
        view.showMessage(Messages.get("product.input.case.mode"));
        view.showOption(1, Constants.ICON_PRODUCT, Messages.get("product.case.upper"));
        view.showOption(2, Constants.ICON_PRODUCT, Messages.get("product.case.title"));
        return view.readInt(Messages.get("app.option.prompt"));
    }

    private MeasurementUnit readMeasurementUnit() {
        view.showMessage(Messages.get("product.input.unit"));
        view.showOption(1, Constants.ICON_PRODUCT, Messages.get("unit.libra"));
        view.showOption(2, Constants.ICON_PRODUCT, Messages.get("unit.kilos"));
        view.showOption(3, Constants.ICON_PRODUCT, Messages.get("unit.bultos"));
        view.showOption(4, Constants.ICON_PRODUCT, Messages.get("unit.toneladas"));
        return parseUnit(view.readInt(Messages.get("app.option.prompt")));
    }

    private MeasurementUnit parseUnit(int choice) {
        return switch (choice) {
            case 1 -> MeasurementUnit.LIBRA;
            case 2 -> MeasurementUnit.KILOS;
            case 3 -> MeasurementUnit.BULTOS;
            case 4 -> MeasurementUnit.TONELADAS;
            default -> null;
        };
    }

    private void showProductList() {
        List<String> lines = presenter.listProducts();
        for (String line : lines) {
            if (line.startsWith("error.")) {
                view.showError(safeGet(line));
            } else {
                view.showMessage(resolveMessage(line));
            }
        }
    }

    private void exportCSV() {
        String fileName  = view.readText(Messages.get("csv.filename"));
        showResult(presenter.exportProductsCSV(fileName));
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