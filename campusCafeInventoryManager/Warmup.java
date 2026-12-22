public class Warmup {
    public static void main(String[] args) {
        int a = (int) 7.9;
        int x = 5;
        double d = x;
        int n = 130;
        byte b = (byte) n;
        System.out.println(a + " " + d + " " + b);
        int day = 2;
        switch (day) {
            case 1: System.out.println("One");
            case 2: System.out.println("Two"); break;
            case 3: System.out.println("Three");
            default: System.out.println("Default");
        }
    }
}