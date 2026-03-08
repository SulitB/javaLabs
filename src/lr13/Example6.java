package lr13;

public class Example6 {
    public static void main(String[] args) {
        // Исправленный порядок catch: сначала конкретное, затем общее
        try {
            String text = null;
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Поймано NullPointerException");
        } catch (Exception e) {
            System.out.println("Поймано Exception");
        }
    }
}
