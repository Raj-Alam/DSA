public class time {
    public static void main(String[] args) {
        int n = 5;
        
        // O(n)
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
        
        // O(n²)
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }
    }
}