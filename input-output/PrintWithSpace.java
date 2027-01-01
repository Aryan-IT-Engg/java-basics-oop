import java.util.Scanner;

class PrintWithSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();
        String b = sc.next();

        // code here
        System.out.print(a+" "+b);
        sc.close();
    }
}