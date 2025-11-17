import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();
        Produto produto3 = new Produto();



        Scanner sc = new Scanner(System.in);


        System.out.println("Digite o nome do produto: "); //Ler nome do produto
        String nome = sc.nextLine();
        produto1.nome = nome;

        System.out.println("Insira o preço do produto: "); //Ler preço
        double preco = sc.nextDouble();
        produto1.preco = preco;

        produto1.exibirInformacoes();

        sc.nextLine();
        System.out.println("Digite o nome do produto: "); //Ler nome do produto
        nome = sc.nextLine();
        produto2.nome = nome;

        System.out.println("Insira o preço do produto: "); //Ler preço
        preco = sc.nextDouble();
        produto2.preco = preco;

        produto2.exibirInformacoes();

        sc.nextLine();
        System.out.println("Digite o nome do produto: ");
        nome = sc.nextLine();
        produto3.nome = nome;

        System.out.println("Insira o preço do produto: ");
        preco = sc.nextDouble();
        produto3.preco = preco;

        produto3.exibirInformacoes();
    }
}
