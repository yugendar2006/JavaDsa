import java.util.Scanner;
class Pattern2 {
    public static void Pattern2(int n) {
    for(int i=0;i<=n;i++){
        for(int j=0;j<i;j++){
              System.out.print("*");
        }
        System.out.println("");
    }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Pattern2(n);
    }
}