import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.println("Insira a quantidade de litros:");
        double litros = input.nextDouble();
        System.out.println("Insira o tipo de combustível, A para Álcool e G para Gasolina:");
        String tipo = input.next();

        double valorLitroAlcool = 1.90;
        double valorLitroGasolina = 2.5;
        double totalPagarAlcool = litros * valorLitroAlcool;
        double totalPagarGasolina = litros * valorLitroGasolina;

        if (tipo.equalsIgnoreCase("A")){
          if (litros<=25){
            System.out.println("Total a pagar: "+ (totalPagarAlcool-totalPagarAlcool*0.035)); 
          }else{
            System.out.println("Total a pagar: "+ (totalPagarAlcool-totalPagarAlcool*0.053));
          }
        }else if (tipo.equalsIgnoreCase("G")) {
          if (litros<=35){
            System.out.println("Total a pagar: "+ (totalPagarGasolina-totalPagarGasolina*0.04));
          }else{
            System.out.println("Total a pagar: "+ (totalPagarGasolina-totalPagarGasolina*0.06));
          }
        }else{
            System.out.println("Tipo de combustível inválido.");
        }
    }
}
