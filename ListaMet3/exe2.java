import java.util.Scanner;
public class exe2
{
    public static void main(String args[]){
        int number;
        boolean check, num;
        Scanner in = new Scanner(System.in);
        System.out.println("Informe a base e a altura");
        number = in.nextInt();
        check = camCheck(number);
        
        num = numCheck(number);
        if (num == true){
            if (check == true){
                System.out.println("Número é capicua : " + number);
            }
        } else{
            System.out.println("Número invalido");
        }
    }
    //método para área do retângulo
    public static boolean camCheck(int n){
        boolean check;
        int unit, dec, hund, thou;
        unit = n % 10;
        dec = n % 100 - unit;
        hund = n % 1000 - unit - dec * 10;
        thou = n / 1000;
        if (unit == thou && dec == hund){
            check = true;
        } else {
            check = false;
        }
        return check;
    }
    
    public static boolean numCheck(int n){
        boolean check;
        if (n / 1000 <= 9 && n / 1000 > 0){
            check = true;
        } else {
            check = false;
        }
        return check;
    }
}