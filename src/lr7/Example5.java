package lr7;

public class Example5 {
    public static void main(String[] args) {
        var base = new BaseClass3("text");
        var withChar = new InheritedClass3("text", 'X');
        var withValue = new InheritedClass4("text", 42);

        base.show();
        withChar.show();
        withValue.show();

        BaseClass3 ref = new InheritedClass4("other text", 7);
        ref.show();
    }
}

class BaseClass3 {
    private String text;

    public BaseClass3(String text) {
        this.text = text;
    }

    public void show() {
        System.out.println(getClass().getSimpleName() + ": text=" + text);
    }

    protected String getText() {
        return text;
    }
}

class InheritedClass3 extends BaseClass3 {
    protected char character;

    public InheritedClass3(String text, char character) {
        super(text);
        this.character = character;
    }

    @Override
    public void show() {
        System.out.println(getClass().getSimpleName() + ": text=" + getText() + ", character=" + character);
    }
}

class InheritedClass4 extends BaseClass3 {
    protected int value;

    public InheritedClass4(String text, int value) {
        super(text);
        this.value = value;
    }

    @Override
    public void show() {
        System.out.println(getClass().getSimpleName() + ": text=" + getText() + ", value=" + value);
    }
}
