import java.util.Scanner;
class Pattern9{
    public static void pattern9(int n){
        //First Pyramid
        for(int i=0;i<n;i++){
             //Space
             for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
             }
             //Stars
             for(int j=0;j<2*i+1;j++){
                System.out.print("*");
             }
             //Space
             for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
             }
             System.out.println();
        }
        //Second Pyramid
        for(int i=0;i<n;i++){
            //Space
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            //Stars
            for(int j=0;j<2*n-(2*i+1);j++){
                System.out.print("*");
            }
            //Space
            for(int j=0;j<i;j++){
                 System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        pattern9(n);
    }
}