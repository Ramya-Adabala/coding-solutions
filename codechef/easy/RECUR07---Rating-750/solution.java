static void printPattern(int n) {
    //Write your code here
    if (n==0) return;
for(int i=0;i<n;i++){
    System.out.print("*");
}
    System.out.println();
    printPattern(n-1);
}
