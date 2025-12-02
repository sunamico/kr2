import java.util.ArrayList;
import java.util.List;

//Це завдання вимагає використання двох шаблонів проектування:Singleton (Одинак), Observer (Спостерігач)

public class EventManager {
    private static EventManager instance;
    private List<EventListener> listeners = new ArrayList<>();

    private EventManager() {}

    // Метод для отримання єдиного екземпляра
    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    // Підписати компонент
    public void subscribe(EventListener listener) {
        listeners.add(listener);
    }

    // Відписати компонент
    public void unsubscribe(EventListener listener) {
        listeners.remove(listener);
    }

    // Сповістити всіх
    public void notify(String eventType, String message) {
        for (EventListener listener : listeners) {
            listener.update(eventType, message);
        }
    }
}