package lr7;

public class Example2 {
    public static void main(String[] args) {
        var superClassObject = new SuperClassTest2("base text");
        System.out.println("text: " + superClassObject.getText() + ", length: " + superClassObject.getLength());

        var subClassObject = new SubClassTest2(42, "sub text");
        System.out.println("text: " + subClassObject.getText() + ", length: " + subClassObject.getLength() + ", value: " + subClassObject.value);

        subClassObject.setStr();
        System.out.println("text: " + subClassObject.getText() + ", length: " + subClassObject.getLength() + ", value: " + subClassObject.value);

        subClassObject.setStr("new text");
        System.out.println("text: " + subClassObject.getText() + ", length: " + subClassObject.getLength() + ", value: " + subClassObject.value);

        subClassObject.setStr(7);
        System.out.println("text: " + subClassObject.getText() + ", length: " + subClassObject.getLength() + ", value: " + subClassObject.value);

        subClassObject.setStr("text with value", 99);
        System.out.println("text: " + subClassObject.getText() + ", length: " + subClassObject.getLength() + ", value: " + subClassObject.value);
    }
}

class SuperClassTest2 {
    private String text;

    SuperClassTest2(String text) {
        this.text = text;
    }

    public void setStr(String text) {
        this.text = text;
    }

    public int getLength() {
        return text == null ? 0 : text.length();
    }

    public String getText() {
        return text;
    }
}

class SubClassTest2 extends SuperClassTest2 {
    public int value;

    SubClassTest2(int value, String text) {
        super(text);
        this.value = value;
    }

    public void setStr() {
        super.setStr(null);
        this.value = 0;
    }

    @Override
    public void setStr(String text) {
        super.setStr(text);
    }

    public void setStr(int value) {
        this.value = value;
    }

    public void setStr(String text, int value) {
        super.setStr(text);
        this.value = value;
    }
}
