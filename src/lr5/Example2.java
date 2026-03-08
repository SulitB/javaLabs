package lr5;

class CharRange {
    private final char from;
    private final char to;

    CharRange(char from, char to) {
        this.from = from;
        this.to = to;
    }

    public String printRange() {
        char start = (char) Math.min(from, to);
        char end = (char) Math.max(from, to);
        StringBuilder result = new StringBuilder();
        for (char c = start; c <= end; c++) {
            result.append(c);
        }

        String range = result.toString();
        System.out.println(range);
        return range;
    }
}

public class Example2 {
    public static void main(String[] args) {
        new CharRange('F', 'X').printRange();
    }
}
