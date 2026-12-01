package NestedLoops;

public class SkipEven {
    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.println(i);
        }
        int n = 30;
        DivisibleThree(n);
        int m = 10;
        reverseNum(m);

        sumOfNum(m);

        int a = 7;
        multipleOfSeven(a);

        int b = 10;
        breakNum(b);
    }

    private static void DivisibleThree(int num) {
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.println(i);
        }
        System.out.println();
    }

    private static void reverseNum(int n) {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println();
    }

    private static void sumOfNum(int n) {
        int sum = 0;
        int i = 1;
        while (i <= 10) {
            sum += i;
            i++;
        }
        System.out.println(sum);
        System.out.println();
    }

    private static void multipleOfSeven(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(7 * i);
        }
        System.out.println();
    }

    private static void breakNum(int n) {
        int i = 1;
        while (i <= n) {
            if (i == 7) {
                break;
            }
            System.out.println(i);
            i++;
        }
    }
}
