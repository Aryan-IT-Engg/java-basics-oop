import java.util.Scanner;

class ScientificFormat {
    public static void main(String[] args) {
        // code here
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        System.out.printf("%.4e%n",a);
        sc.close();
    }
}