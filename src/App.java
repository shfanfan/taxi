public class App {    // דוגמה לשימוש
    public static void main(String[] args) {
        Taxi t = new Taxi(154, 3);
        System.out.println(t); // Taxi number 154, Num Pass: 3, Current Pass: 0

        t.setCurrentPass(2);
        System.out.println(t.getCurrentPass()); // 2

        t.setTaxiId(123);
        System.out.println(t.getTaxiId()); // 123

        System.out.println(t.toString()); // Taxi number 123, Num Pass: 3, Current Pass: 2
    }
}
