import java.util.Scanner;
public class exe1
{
    public static void main(String args[]){
        double grade;
        String nota;
        Scanner in = new Scanner(System.in);
        System.out.println("Informe a nota");
        grade = in.nextDouble();
        nota = gradeCalc(grade);
        
        System.out.println("nota : " + nota);
    }
    //método para área do retângulo
    public static String gradeCalc(double g){
        String grade = ""; 
        if (g <= 10 && g >= 0){
            if (g < 3){
                grade = "E";
            } else if(g >= 3 && g < 5){
                grade = "D";
            } else if(g >= 5 && g < 7){
                grade = "C";
            } else if(g >= 7 && g < 9){
                grade = "B";
            } else if(g >= 9){
                grade = "A";
            }
        } else{
            grade = "nota invalida";
        }
        return grade;
    }
}