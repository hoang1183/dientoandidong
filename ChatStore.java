package chatserver;

public class ChatStore {
    private static StringBuilder data = new StringBuilder();

    public static synchronized void add(String user, String html) {
        data.append(html);
    }

    public static synchronized String get() {
        return data.toString();
    }
}
