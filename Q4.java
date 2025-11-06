import java.util.Scanner;
public class Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Integer contadorSim = 0;
        String resposta;

        System.out.println("Telefonou para a vítima? (S/N):");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Esteve no local no crime? (S/N):");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Mora perto da vítima? (S/N)");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Devia para a vítima? (S/N):");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Já trabalhou para a vítima? (S/N):");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Foi vista nas proximidades no dia do crime? (S/N):");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Possui algum objeto da vítima? (S/N):");
        resposta = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }
        System.out.println("Tentou fugir após o crime? (S/N):");
        resposta  = input.nextLine();
        if (resposta.equalsIgnoreCase("S")){
            contadorSim++;
        }

        if (contadorSim < 3 && contadorSim > 0){
            System.out.println("Suspeito");
        }else if (contadorSim == 3 || contadorSim == 4){
            System.out.println("Cúmplice");
        }else if (contadorSim >= 5){
            System.out.println("Assasino");
        }else{
            System.out.println("Inocente");
        }
        }    
    }

