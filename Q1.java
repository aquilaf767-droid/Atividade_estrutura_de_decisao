import java.util.Scanner;
public class Q1{
    public static void main(String[] args){
    Scanner input=new Scanner(System.in);
    System.out.println("Informe seu sálario:");
       double salario=input.nextDouble();
       double Percentual;
    if(salario<=280){
         Percentual=20;
    }else if(salario<=700){
         Percentual=15;
    }else if(salario<=1500){
         Percentual=10;
    }else{
         Percentual=5;
    }
    System.out.println("Salário bruto:"+ salario);
    System.out.println("Percentual de aumento:"+ Percentual + "%");
    System.out.println("Valor do aumento:"+ (salario*(Percentual/100)));
    System.out.println("Novo salário:"+ (salario+salario*(Percentual/100)));
}
}
