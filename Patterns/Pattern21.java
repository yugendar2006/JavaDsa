import java.util.Scanner;
class Pattern21 {
    public static void pattern21(int n) {
     for(int i=1;i<=n;i++){
        //First stars and last stars
        if(i==1 || i==n){
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
        }
        else{//Middle rows
        //First star loop
        for(int j=1;j<=1;j++){
            System.out.print("*");
        }
        //Space loop
        for(int j=1;j<=n-2;j++){
            System.out.print(" ");
        }
        //Second Star loop
        for(int j=1;j<=1;j++){
            System.out.print("*");
        }
    }
        System.out.println();
     }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern21(n);
    }
}