//9 8 7 6
//5 4 3
//2 1
//0
public class Pattern3 {
    public static void main(String[] args)
    {
        int i,j,k=9;
        for(i=4;i>=1;i--)
        {
            for(j=1;j<=i;j++)
            {
            System.out.print(k--+" ");
        }
        System.out.println();
    }
}
}
