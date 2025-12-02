public class Main {
    public static void main(String[] args) {
        EventManager manager = EventManager.getInstance();

        LoggerModule logger = new LoggerModule();
        UserInterface ui = new UserInterface();
        AuthModule auth = new AuthModule();

        manager.subscribe(logger);
        manager.subscribe(ui);
        manager.subscribe(auth);

        // 1. Вхід
        auth.loginUser("Руслана");

        // 2. Помилка
        auth.accessError("/admin-panel");

        // 3. Вихід
        auth.logoutUser("Руслана");
    }
}