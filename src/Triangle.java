public class Triangle {
    int a;
    int b;
    int c;

    public void area(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;

        int number1 = (this.a + this.b + this.c) / 2;
        int number2 = number1 * (number1 - this.a) * (number1 - this.b) * (number1 - this.c);

        if (number2 <= 0) {
            System.out.println("bul sandar menen uch burchtuk tuzo albaicin");
            return;
        }

        int area = (int) Math.sqrt(number2);
        System.out.println("uch burchtuktun ainty: " + area);
    }
}
