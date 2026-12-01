package app;

public class AutoLocMain {
    public static void main(String[] args) {
        DataLoader dataLoader = new DataLoader();
        dataLoader.load();

        MenuPrincipal menu = new MenuPrincipal(dataLoader.getAgence());
        menu.start();
    }
}
