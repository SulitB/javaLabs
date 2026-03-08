package lr7;

public class Example4 {
    public static void main(String[] args) {
        var base = new BaseClass2('X');
        var baseCopy = new BaseClass2(base);
        baseCopy.character = 'Y';
        System.out.println("base: " + base.character + ", copy: " + baseCopy.character);

        var inherited = new InheritedClass2('X', "text");
        var inheritedCopy = new InheritedClass2(inherited);
        inheritedCopy.character = 'Y';
        inheritedCopy.text = "copy";
        System.out.println("inherited: " + inherited.character + ", " + inherited.text);
        System.out.println("copy: " + inheritedCopy.character + ", " + inheritedCopy.text);

        var finalObject = new FinalClass2('X', "text", 42);
        var finalCopy = new FinalClass2(finalObject);
        finalCopy.character = 'Y';
        finalCopy.text = "copy";
        finalCopy.value = 43;
        System.out.println("final: " + finalObject.character + ", " + finalObject.text + ", " + finalObject.value);
        System.out.println("copy: " + finalCopy.character + ", " + finalCopy.text + ", " + finalCopy.value);
    }
}

class BaseClass2 {
    public char character;

    public BaseClass2(char character) {
        this.character = character;
    }

    public BaseClass2(BaseClass2 other) {
        this.character = other.character;
    }
}

class InheritedClass2 extends BaseClass2 {
    public String text;

    public InheritedClass2(char character, String text) {
        super(character);
        this.text = text;
    }

    public InheritedClass2(InheritedClass2 other) {
        super(other);
        this.text = other.text == null ? null : new String(other.text);
    }
}

final class FinalClass2 extends InheritedClass2 {
    public int value;

    public FinalClass2(char character, String text, int value) {
        super(character, text);
        this.value = value;
    }

    public FinalClass2(FinalClass2 other) {
        super(other);
        this.value = other.value;
    }
}
