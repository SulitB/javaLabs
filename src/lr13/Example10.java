package lr13;

public class Example10 {
    public static void main(String[] args) {
        // return в try и finally
        int result = testReturn();
        System.out.println("Результат метода: " + result);
    }

    private static int testReturn() {
        try {
            System.out.println("Блок try");
            return 1;
        } finally {
            System.out.println("Блок finally (переопределяет return)");
            return 2;
        }
    }
}
