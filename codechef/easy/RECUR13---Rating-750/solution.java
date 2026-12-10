import java.util.Scanner;

class Codechef {
    static String binary(int n) {
        //Write your code here
        if (n==0) return "";
        return binary(n/2)+(n&1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(binary(n));
        scanner.close();
    }
}
