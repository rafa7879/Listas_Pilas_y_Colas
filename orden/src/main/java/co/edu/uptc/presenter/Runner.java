package co.edu.uptc.presenter;

import co.edu.uptc.view.menus.MainMenu;

public class Runner {

    public static void run() {

 org.apache.logging.log4j.LogManager.getLogger(Runner.class).warn("LOG4J2 FUNCIONANDO CORRECTAMENTE");

        Presenter presenter = new Presenter();
        new MainMenu(presenter).start();
    }
}