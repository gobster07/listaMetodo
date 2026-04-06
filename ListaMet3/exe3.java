import java.util.Scanner;
import java.lang.Package;
public class exe3
{
    public static void main(String args[]){
        System.out.print('\u000C');

        Scanner in = new Scanner(System.in);

        double v1, v2, ans;
        int mod;
        System.out.println("Informe a operação");
        System.out.println("1 - +");
        System.out.println("2 - -");
        System.out.println("3 - *");
        System.out.println("4 - /");
        System.out.println("5 - %");
        mod = in.nextInt();
        System.out.println("Informe valor 1");
        v1 = in.nextDouble();
        System.out.println("Informe valor 2");
        v2 = in.nextDouble();

        switch(mod){
            case 1:
                ans = sum(v1,v2);
                System.out.println(ans);
                break;
            case 2:
                ans = min(v1,v2);
                System.out.println(ans);
                break;
            case 3:
                ans = mult(v1,v2);
                System.out.println(ans);
                break;
            case 4:
                ans = div(v1,v2);
                System.out.println(ans);
                break;
            case 5:
                ans = rest(v1,v2);
                System.out.println(ans);
                break;
        }
    }

    public static double sum(double v1, double v2){
        double ans = v1 + v2;
        System.out.println(ans);
        return ans;
    }
    
    public static double min(double v1, double v2){
        double ans = v1 - v2;
        System.out.println(ans);
        return ans;
    }
    
    public static double mult(double v1, double v2){
        double ans = v1 * v2;
        System.out.println(ans);
        return ans;
    }
    
    public static double div(double v1, double v2){
        double ans = v1 / v2;
        System.out.println(ans);
        return ans;
    }
    
    public static double rest(double v1, double v2){
        double ans = v1 % v2;
        System.out.println(ans);
        return ans;
    }
}