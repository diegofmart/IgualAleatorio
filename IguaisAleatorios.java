import java.util.Random;

public class IguaisAleatorios   {
    public static void main(String[] args) {

        Random random = new Random();

        int numero1, numero2;
        int tentativas = 0;

        do {
            numero1 = random.nextInt(1000) + 1; 
            numero2 = random.nextInt(1000) + 1; 
            tentativas++;
        } while (numero1 != numero2);

        System.out.println("Após " + tentativas + 
            " tentativas, os dois números gerados são iguais a " + numero1);
            System.out.println(" Criado por Diego F.");
    }
}