package lr5;

class IntRange {
    private int min;
    private int max;

    public IntRange(int min, int max) {
        this.min = Math.min(min, max);
        this.max = Math.max(min, max);
    }

    public IntRange(int value) {
        this.min = value;
        this.max = value;
    }

    public void setRange(int min, int max) {
        setRangeImpl(min, max);
    }

    public void setRange(int value) {
        setRangeImpl(value);
    }

    public void print() {
        System.out.println(min);
        System.out.println(max);
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    private void setRangeImpl(int... values) {
        int nextMin = min;
        int nextMax = max;
        for (int value : values) {
            nextMin = Math.min(nextMin, value);
            nextMax = Math.max(nextMax, value);
        }
        min = nextMin;
        max = nextMax;
    }
}

public class Example6 {
    public static void main(String[] args) {
        var r = new IntRange(5, 1);
        r.print();
        System.out.println();

        var r2 = new IntRange(2, 7);
        r2.print();
        System.out.println();

        var r3 = new IntRange(7);
        r3.print();
        System.out.println();

        var r4 = new IntRange(-5);
        r4.print();
        System.out.println();

        r4.setRange(4, 1);
        r4.print();
        System.out.println();

        r4.setRange(1, 3);
        r4.print();
        System.out.println();

        r4.setRange(9);
        r4.print();
        System.out.println();

        r4.setRange(-19);
        r4.print();
        System.out.println();
    }
}
