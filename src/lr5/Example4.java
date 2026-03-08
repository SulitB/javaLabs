package lr5;

class IntAndCharContainer {
    private final int i;
    private final char c;

    public IntAndCharContainer(int i, char c) {
        this.i = i;
        this.c = c;
    }

    public IntAndCharContainer(double initializer) {
        int intPart = (int) initializer;
        this.c = (char) intPart;
        this.i = (int) (Math.abs(initializer) * 100) % 100;
    }

    public int getI() {
        return i;
    }

    public char getC() {
        return c;
    }
}

public class Example4 {
    public static void main(String[] args) {
        var c = new IntAndCharContainer(65.1267);
        System.out.println(c.getC());
        System.out.println(c.getI());
        System.out.println();
        var c1 = new IntAndCharContainer(115, 'Z');
        System.out.println(c1.getC());
        System.out.println(c1.getI());
        System.out.println();
    }
}
