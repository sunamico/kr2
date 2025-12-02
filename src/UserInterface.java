public class UserInterface implements EventListener {
    @Override
    public void update(String eventType, String message) {
        if ("LOGIN".equals(eventType)) {
            System.out.println("[UserInterface]: Ласкаво просимо!");
        } else if ("ERROR".equals(eventType)) {
            System.out.println("[UserInterface]: Увага! Щось пішло не так.");
        } else if ("LOGOUT".equals(eventType)) {
            System.out.println("[UserInterface]: До побачення!");
        }
    }
}