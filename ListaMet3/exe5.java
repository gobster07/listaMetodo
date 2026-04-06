import java.util.Scanner;
public class exe5
{
    public static void main (String atgs[]){
        Scanner in = new Scanner(System.in);

        double v1, v2, v3, v4;
        String ans;

        System.out.println("\finforme 4 valores");
        v1 = in.nextInt();
        v2 = in.nextInt();
        v3 = in.nextInt();
        v4 = in.nextInt();

        ans = sort(v1,v2,v3,v4);

        System.out.println(ans);
    }

    // Método para ordenar os 4 valores
    public static String sort(double n1, double n2, double n3, double n4) {
        // Comparação e impressão em ordem crescente
        if (n1 <= n2 && n1 <= n3 && n1 <= n4) {
            n1 + " ";
            if (n2 <= n3 && n2 <= n4) {
                System.out.print(n2 + " ");
                if (n3 <= n4) {
                    System.out.print(n3 + " " + n4);
                } else {
                    System.out.print(n4 + " " + n3);
                }
            } else if (n3 <= n2 && n3 <= n4) {
                System.out.print(n3 + " ");
                if (n2 <= n4) {
                    System.out.print(n2 + " " + n4);
                } else {
                    System.out.print(n4 + " " + n2);
                }
            } else {
                System.out.print(n4 + " ");
                if (n2 <= n3) {
                    System.out.print(n2 + " " + n3);
                } else {
                    System.out.print(n3 + " " + n2);
                }
            }
        } else if (n2 <= n1 && n2 <= n3 && n2 <= n4) {
            System.out.print(n2 + " ");
            if (n1 <= n3 && n1 <= n4) {
                System.out.print(n1 + " ");
                if (n3 <= n4) {
                    System.out.print(n3 + " " + n4);
                } else {
                    System.out.print(n4 + " " + n3);
                }
            } else if (n3 <= n1 && n3 <= n4) {
                System.out.print(n3 + " ");
                if (n1 <= n4) {
                    System.out.print(n1 + " " + n4);
                } else {
                    System.out.print(n4 + " " + n1);
                }
            } else {
                System.out.print(n4 + " ");
                if (n1 <= n3) {
                    System.out.print(n1 + " " + n3);
                } else {
                    System.out.print(n3 + " " + n1);
                }
            }
        } else if (n3 <= n1 && n3 <= n2 && n3 <= n4) {
            System.out.print(n3 + " ");
            if (n1 <= n2 && n1 <= n4) {
                System.out.print(n1 + " ");
                if (n2 <= n4) {
                    System.out.print(n2 + " " + n4);
                } else {
                    System.out.print(n4 + " " + n2);
                }
            } else if (n2 <= n1 && n2 <= n4) {
                System.out.print(n2 + " ");
                if (n1 <= n4) {
                    System.out.print(n1 + " " + n4);
                } else {
                    System.out.print(n4 + " " + n1);
                }
            } else {
                System.out.print(n4 + " ");
                if (n1 <= n2) {
                    System.out.print(n1 + " " + n2);
                } else {
                    System.out.print(n2 + " " + n1);
                }
            }
        } else {
            System.out.print(n4 + " ");
            if (n1 <= n2 && n1 <= n3) {
                System.out.print(n1 + " ");
                if (n2 <= n3) {
                    System.out.print(n2 + " " + n3);
                } else {
                    System.out.print(n3 + " " + n2);
                }
            } else if (n2 <= n1 && n2 <= n3) {
                System.out.print(n2 + " ");
                if (n1 <= n3) {
                    System.out.print(n1 + " " + n3);
                } else {
                    System.out.print(n3 + " " + n1);
                }
            } else {
                System.out.print(n3 + " ");
                if (n1 <= n2) {
                    System.out.print(n1 + " " + n2);
                } else {
                    System.out.print(n2 + " " + n1);
                }
            }
        }
    }
}