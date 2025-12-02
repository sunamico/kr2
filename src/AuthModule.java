public class AuthModule implements EventListener {

    // Вхід користувача
    public void loginUser(String username) {
        System.out.println("\n[AuthModule]: Користувач " + username + " авторизувався.");
        EventManager.getInstance().notify("LOGIN", "Користувач " + username + " увійшов у систему.");
    }

    // Вихід користувача
    public void logoutUser(String username) {
        System.out.println("\n[AuthModule]: Користувач " + username + " ініціював вихід.");
        EventManager.getInstance().notify("LOGOUT", "Користувач " + username + " завершив сеанс.");
    }

    // Помилка доступу
    public void accessError(String resource) {
        System.out.println("\n[AuthModule]: Помилка доступу.");
        EventManager.getInstance().notify("ERROR", "Спроба доступу до " + resource + " заборонена.");
    }

    @Override
    public void update(String eventType, String message) {
    }
}