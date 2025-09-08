import java.util.Scanner;
public class Table {
    public static void main(String args[])
    {
        try(Scanner sc=new Scanner(System.in))
        {
        int i,n;
        System.out.print("Enter number ");
        n=sc.nextInt();
        for(i=1;i<=10;i++)
        System.out.println(n+"x"+i+"="+n*i);
        sc.close();
    }
    
}
}