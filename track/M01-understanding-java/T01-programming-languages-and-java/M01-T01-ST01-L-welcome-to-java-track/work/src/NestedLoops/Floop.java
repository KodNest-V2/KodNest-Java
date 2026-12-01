package NestedLoops;

public class Floop {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 3) {
                    break;
                }
                System.out.println(j);
            }
            System.out.println();
        }
    }
}
