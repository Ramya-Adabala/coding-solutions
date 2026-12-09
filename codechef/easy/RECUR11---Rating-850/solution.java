import java.util.Scanner;

class Codechef {
    static String checkPalindrome(String s, int n) {
        //Write your code here
        int i=0,j=n-1;
        while(i<=j){
        if(s.charAt(i)==s.charAt(j)){
            i++;j--;
        }
        else return "NO";}
    return "Yes";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        System.out.println(checkPalindrome(s, 0));
        scanner.close();
    }
}
