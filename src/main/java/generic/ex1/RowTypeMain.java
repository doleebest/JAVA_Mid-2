package generic.ex1;

public class RowTypeMain {
    public static void main(String[] args) {
        Genericbox integerBox = new Genericbox();
//        Genericbox<Object> integerBox = new Genericbox<>(); // 권장
        integerBox.set(10);
        Object result = integerBox.get();
        System.out.println("result = " + result);
    }
}
