import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Informe as horas trabalhadas:");
          int horas=input.nextInt();
        System.out.println("Informe o ganho por hora:");
          double ganho=input.nextDouble();
          double salario=horas*ganho;
        System.out.println("Salário bruto:"+ salario);
          double inss=salario*0.1;
          double fgts=salario*0.11;
          double salariol=salario-inss+fgts;
        if(salario<=1518){
            System.out.println("Salário líquido:"+ salariol);
        }else if(salario<=2700){
            System.out.println("Salário líquido:"+ (salariol-salario*0.05));
        }else if(salario<=3400){
            System.out.println("Salário líquido:"+ (salariol-salario*0.1));
        }else{
            System.out.println("Salário líquido:"+ (salariol-salario*0.2));
        }
    }
}
