import java.util.Scanner;
class Pattern17{
    public static void pattern17(int n){
        for(int i=1;i<=n;i++){
            //Space
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //Increasing Alphabets
            char ch = 'A';
            for(int j=1;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            //Decreasing Alphabets
            ch--;
            ch--;
            for(int j=1;j<i;j++){
                System.out.print(ch);
                ch--;
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern17(n);
    }
}