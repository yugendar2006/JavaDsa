import java.util.Scanner;
class Pattern18{
    public static void pattern18(int n){
        for(int i=1;i<=n;i++){
            char ch = (char)('A'+n-i);
            for(int j=1;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern18(n);
    }
}