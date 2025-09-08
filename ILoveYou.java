public class ILoveYou {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.print("   ");
            for (int j = 0; j < 5; j++) {
                if (i == 0 || i == 4 || j == 2) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println();

        int n = 6;
        for (int i = n / 2; i <= n; i += 2) {
            for (int j = 1; j < n - i; j += 2)
                System.out.print(" ");
            for (int j = 1; j <= i; j++)
                System.out.print("*");
            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");
            for (int j = 1; j <= i; j++)
                System.out.print("*");
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = i; j < n; j++)
                System.out.print(" ");
            for (int j = 1; j <= (i * 2) - 1; j++)
                System.out.print("*");
            System.out.println();
        }

        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print("   ");
            for (int j = 0; j < 5; j++) {
                if ((j == 0 || j == 4) && i != 4 || (i == 4 && j > 0 && j < 4)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
