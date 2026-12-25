import java.util.Scanner;
class Pattern7{
    public static void pattern7(int n){
        for(int i=0;i<n;i++){
            //Space
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            //Star
            for(int j=0;j<2*i+1;j++){
                System.out.print("*");
            }
            //Space
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern7(n);
    }
}