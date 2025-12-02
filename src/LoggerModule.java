public class LoggerModule implements EventListener {
    @Override
    public void update(String eventType, String message) {
        System.out.println("[Logger]: Отримано подію '" + eventType + "' -> " + message);
    }
}