import java.util.Scanner;

class Codechef {
    static String checkPalindrome(String s, int n) {
        if (n > s.length() / 2) {
            return "Yes";
        }
        if (s.charAt(n) != s.charAt(s.length() - n - 1)) {
            return "No";
        }
        return checkPalindrome(s, n + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        System.out.println(checkPalindrome(s, 0));
        scanner.close();
    }
}
