public class Carteira {
    public static void main(String[] args){
        double carteira = 5000;
        double produto1 = 67.99;
        double produto2 = 156.60;
        double produto3 = 400.00;
        double produto = produto1 + produto2 + produto3;
        double resCarteira = carteira - produto;

        System.out.println("Você tem " + carteira + " na sua carteira" );
        System.out.println("Você gastou em 3 produtos um total de " + produto);
        System.out.println("voce ficou com " + resCarteira);

    }
}
