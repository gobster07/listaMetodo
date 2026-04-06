import java.util.Scanner;
public class exe4
{
    public static void main(String args[]){
        double hourS, hourF, totalTime, dayS, dayF, check;
        
        Scanner in = new Scanner(System.in);
        System.out.println("Qual a hora de Inicio ? hora,minuto");
        hourS = in.nextDouble();
        System.out.println("Qual o dia de Inicio ?");
        dayS = in.nextDouble();
        System.out.println("Qual o horario do Final hora,minuto");
        hourF = in.nextDouble();
        System.out.println("Qual o dia do Final ?");
        dayF = in.nextDouble();

        check = dayCheck(hourS, hourF, dayS, dayF);
        totalTime = totalT(hourS, hourF, dayS, dayF);

        if (check == 1){
            System.out.println(totalTime);
        } else{
            System.out.println("Partida maior que 24 horas");
        } 
    }
    //método para área do retângulo
    public static double dayCheck(double hS, double hF,double dS, double dF){
        double totalTime;
        totalTime = 0;
        if(dF - dS <= 1){
            if(dF - dS == 1 && hF > hS){
                totalTime = 0;
            } else if(dF - dS != 1 || dF - dS == 1 && hS >= hF){
                totalTime = 1;
            }
        } else{
            totalTime = 0;
        }
        return totalTime;
    }

    public static double totalT(double hS, double hF, double dS, double dF){
        double totalTime;
        totalTime = 0;
        if(hS < hF && dF - dS == 0){
            totalTime = (hF * 60 * 24)-(hS * 60);
            totalTime = (totalTime / 60) + (totalTime%60);
        } else if(dF - dS == 1){
            totalTime = (hF * 60)-(hS * 60);
            totalTime = (totalTime / 60) + (totalTime%60);
        }
        return totalTime;     
    }
}