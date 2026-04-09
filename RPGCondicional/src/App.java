   import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       // System.out.println("Hello, World!");

       System.out.println("Digite sua idade: ");
       Scanner entrada = new Scanner(System.in);

       int idade = entrada.nextInt();

        if(idade >= 18 || idade %2 == 0){
          System.out.println("Olá aventureiro!");
       }
       else{
        System.out.println("Muito Jovem, Volte daqui uns anos!");
       }
        


    }
}
