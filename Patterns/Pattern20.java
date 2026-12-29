import java.util.Scanner;
class Pattern20 {
    public static void pattern20(int n) {
    for(int i=1;i<2*n;i++){
        //stars
        if(i<=n){
           for(int j=1;j<=i;j++){
            System.out.print("*");
           }
        }
        else{
            for(int j=1;j<=2*n-i;j++){
                System.out.print("*");
            }
        }
        //Space
        if(i<=n){
            for(int j=1;j<=2*n-(2*i);j++){
            System.out.print(" ");
        }
        }
        else{
            for(int j=1;j<=2*i-2*n;j++){
                System.out.print(" ");
            }
        }
        //stars
        if(i<=n){
           for(int j=1;j<=i;j++){
            System.out.print("*");
           }
        }
        else{
            for(int j=1;j<=2*n-i;j++){
                System.out.print("*");
            }
        }
       System.out.println();
    }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern20(n);
    }
}