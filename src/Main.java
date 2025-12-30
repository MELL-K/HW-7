//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        for (int i = 0; i < 10; i++) {
            System.out.println("Целое число " + i);
        }

        System.out.println("Задача 2");
        for (int a = 10; a > 1; a--) {
            System.out.println("Целое число " + a);
        }

        System.out.println("Задача 3");
        for (int b = 0; b < 17; b = b + 2) {
            System.out.println("Чётное число " + b);
        }

        System.out.println("Задача 4");
        for (int c = 10; c > -10; c--) {
            System.out.println("Целое число " + c);
        }

        System.out.println("Задача 5");
        for (int d = 1904; d < 2096; d = d + 4) {
            System.out.println(d + " год является високосным");
        }

        System.out.println("Задача 6");
        for (int e = 7; e < 99; e = e + 7) {
            System.out.println(e);
        }

        System.out.println("Задача 7");
        for (int f = 2; f < 513; f = f * 2) {
            System.out.println(f);
        }

        System.out.println("Задача 8");
        int s = 29000;
        int total = 0;
        for (int i = 1; i < 13; i++) {
            total = s + total;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println("Задача 9");
        int t = 29000;
        int sum = 0;
        for (int i = 1; i < 13; i++) {
            sum = sum + sum / 100;
            sum = t + sum;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + sum + " рублей");
        }

        System.out.println("Задача 10");
        int g = 2;
        int h = 2;
        for (int i = 1; i < 11; i++) {
            h = g * i;
            System.out.println(g + "*" + i + "=" + h);
        }
    }
}