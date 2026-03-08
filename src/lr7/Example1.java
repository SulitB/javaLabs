package lr7;

public class Example1 {
    public static void main(String[] args) {
        var superClassObject = new SuperClassTest("base text");
        System.out.println(superClassObject);
        var subClassObject1 = new SubClassTest("base text");
        System.out.println(subClassObject1);
        var subClassObject2 = new SubClassTest("base text", "extra text");
        System.out.println(subClassObject2);
    }
}

class SuperClassTest {
    private final String text;

    SuperClassTest(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": text=" + text;
    }

    protected String getText() {
        return text;
    }
}

class SubClassTest extends SuperClassTest {
    private final String extraText;

    SubClassTest(String text) {
        super(text);
        this.extraText = null;
    }

    SubClassTest(String text, String extraText) {
        super(text);
        this.extraText = extraText;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": text=" + getText() + ", extraText=" + extraText;
    }
}
