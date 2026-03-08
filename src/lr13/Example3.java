package lr13;

public class Example3 {
    public static void main(String[] args) {
        // Перехват исключения подходящим классом из нескольких catch
        try {
            int a = 10;
            int b = 0;
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("Поймано ArithmeticException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Поймано Exception: " + e.getMessage());
        }
    }
}
