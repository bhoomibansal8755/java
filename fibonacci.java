import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int sum=10;
        int b=s.nextInt();
        int c=s.nextInt();
        for (int i=0;i<=sum;i++);
        // for adding first element and second element
        int next = b+c;
        //  updating the no.
        b=c;
        c=next;
        System.out.println(next);
        s.close();
    }
}
