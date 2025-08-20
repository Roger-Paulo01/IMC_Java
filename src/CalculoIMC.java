import java.util.Scanner;

public class CalculoIMC {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double p, alt, imc;
        System.out.println("digite o seu peso: ");
        p = leitor.nextDouble();
        System.out.println("digite sua altura: ");
        alt = leitor.nextDouble();
        imc = p/(alt*2);
        if (imc < 18.5) {
            System.out.println("Você está abaixo do peso");
        }
        else if (imc >18.5 && imc < 25)
            System.out.println("seu peso é normal");
        else if (imc >= 25 && imc< 30)
            System.out.println("você está com sobrepeso");
        else if (imc >= 30 && imc < 35)
            System.out.println("você tem obesidade grau 1º");
        else if (imc > 35 && imc < 40)
            System.out.println("Você tem obesidade de 2º");
        else if (imc >= 40)
            System.out.println("Você tem obesidade de 3º, nem a cirurgia vai te salvar. esquece fiii");

    }
}