import java.util.Scanner;
class Pattern3{
    public static void pattern3(int n) {
      for(int i=0;i<n;i++){
        for(int j=1;j<=i+1;j++){
            System.out.print(j+" ");
        }
        System.out.println("");
      }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        pattern3(n);
    }
}