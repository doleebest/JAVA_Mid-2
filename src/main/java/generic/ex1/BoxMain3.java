package generic.ex1;

public class BoxMain3 {
    public static void main(String[] args) {
        Genericbox<Integer> integerBox = new Genericbox<Integer>(); // 생성 시점에 T의 타입이 결정됨
        integerBox.set(10);
//        integerBox.set("100"); // 컴파일 오류. integer 타입만 허용
        Integer integer = integerBox.get(); // Integer 타입 반환 (캐스팅 x)
        System.out.println("integer = " + integer);

        Genericbox<String> stringbox = new Genericbox<String>();
        stringbox.set("hello");
//        stringbox.set(10);
        stringbox.get();

        // 원하는 모든 타입 가능
        Genericbox<Double> doubleBox = new Genericbox<>();
        doubleBox.set(10.5);
        Double doubleValue = doubleBox.get();
        System.out.println("doubleValue = " + doubleValue);

        // 타입 추론: 생성하는 제네릭 타입 생략 가능
        Genericbox<Integer> integerbox2 = new Genericbox<>();

    }
}
