import java.util.Scanner;
class Pattern22{
    public static void pattern22(int n) {
    for(int i=1;i<2*n;i++){
        for(int j=1;j<2*n;j++){
            int top = i - 1;
            int left = j - 1;
            int right = 2*n - 1 - j;
            int bottom = 2*n - 1 - i;
            int min = Math.min(Math.min(top, bottom),
                                   Math.min(left, right));

                System.out.print(n - min);
        }
              System.out.println();
        }

    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern22(n);
    }
}