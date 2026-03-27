package co.edu.uptc;

import co.edu.uptc.presenter.Presenter;
import co.edu.uptc.view.menus.MainMenu;

public class Main {
public static void main(String[] args) {
    System.setProperty("log4j2.configurationFile", "log4j2-spring.xml");
    
    Presenter presenter = new Presenter();
    new MainMenu(presenter).start();
}
}