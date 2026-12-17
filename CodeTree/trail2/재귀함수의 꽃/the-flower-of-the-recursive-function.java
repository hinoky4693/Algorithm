import java.util.Scanner;
public class Main {

    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        
        func(n);

    }

    public static void func(int i) {

        if(i < 1) return;
        
        System.out.print(i + " ");

        func(i - 1);

        System.out.print(i + " ");
    }
}