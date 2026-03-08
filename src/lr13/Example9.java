package lr13;

public class Example9 {
    public static void main(String[] args) {
        // try-finally и return в блоке try
        int result = testReturn();
        System.out.println("Результат метода: " + result);
    }

    private static int testReturn() {
        try {
            System.out.println("Блок try");
            return 1;
        } finally {
            System.out.println("Блок finally");
        }
    }
}
