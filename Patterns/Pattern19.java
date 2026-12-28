import java.util.Scanner;
class Pattern19 {
    public static void pattern19(int n) {
    for(int i=1;i<=2*n;i++){
        //first star
        if(i<=n){
        for(int j=1;j<=n-i+1;j++){
            System.out.print("*");
           }
        }
        else{
        for(int j=1;j<=i-n;j++){
            System.out.print("*");
          }
        }
         //Space
        if(i<=n){
          for(int j=0;j<2*(i-1);j++){
            System.out.print(" ");
          }
        }
        else{
            for(int j=0;j<2*(2*n-i);j++){
                System.out.print(" ");
            }
        }
        //Next Stars
         if(i<=n){
        for(int j=1;j<=n-i+1;j++){
            System.out.print("*");
           }
        }
        else{
        for(int j=1;j<=i-n;j++){
            System.out.print("*");
          }
        }
        System.out.println();
    }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern19(n);
    }
}