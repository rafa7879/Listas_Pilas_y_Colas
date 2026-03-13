package co.edu.uptc.view.menus;

import co.edu.uptc.view.Constants;
import co.edu.uptc.view.View;
import co.edu.uptc.view.i18n.Messages;

public class SubMenuProduct {

    private final View view;

    public SubMenuProduct(View view) {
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
        view.showHeader(Messages.get("product.title"));
        view.showOption(1, Constants.ICON_ADD,    Messages.get("product.add"));
        view.showOption(2, Constants.ICON_LIST,   Messages.get("product.list"));
        view.showOption(3, Constants.ICON_EXPORT, Messages.get("product.export"));
        view.showSeparator();
        view.showOption(4, Constants.ICON_BACK,   Messages.get("app.back"));
        view.showOption(0, Constants.ICON_EXIT,   Messages.get("app.exit"));
        System.out.println();
    }

    private void processOption(int option) {
        switch (option) {
            case 1 -> addProduct();
            case 2 -> showProductList();
            case 3 -> exportCSV();
            case 4 -> backMainMenu();
            case 0 -> {}
            default -> view.showError(Messages.get("app.option.invalid"));
        }
    }

    private void addProduct() {
        float  id   = (float) view.readDouble(Messages.get("product.input.id"));
        String desc = view.readText(Messages.get("product.input.desc"));
        double price = view.readDouble(Messages.get("product.input.price"));
        String unit = view.readText(Messages.get("product.input.unit"));
        // TODO: controller.addProduct(id, desc, price, unit);
        view.showSuccess(Messages.get("product.added"));
    }

    private void showProductList() {
        // TODO: controller.getProductList() → mostrar resultados
        view.showMessage(Messages.get("error.empty.list"));
    }

    private void exportCSV() {
        String fileName = view.readText(Messages.get("csv.filename"));
        // TODO: controller.exportProductsCSV(fileName);
        view.showSuccess(Messages.get("csv.success"));
    }

    private void backMainMenu() {}
}