import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o tamanho da área em metros quadrados: ");
        double area = en.nextDouble();

        double litrosNecessarios = area / 6.0;

        int latas = (int) Math.ceil(litrosNecessarios / 18.0);
        double precoLatas = latas * 80.0;

        int galoes = (int) Math.ceil(litrosNecessarios / 3.6);
        double precoGaloes = galoes * 25.0;

        System.out.println("Compra apenas latas de 18 litros:");
        System.out.println("Quantidade de latas: " + latas);
        System.out.println("Preço total: R$ " + precoLatas);

        System.out.println("\nCompra apenas galões de 3,6 litros:");
        System.out.println("Quantidade de galões: " + galoes);
        System.out.println("Preço total: R$ " + precoGaloes);
    }
}
