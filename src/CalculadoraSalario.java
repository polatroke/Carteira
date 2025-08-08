public class CalculadoraSalario {
    public static void main(String[] args){
        double salarioBruto = 5000.00;
        double perInss = 11.5;
        double perIr = 27.5;
        double vlrInss = salarioBruto * perInss / 100;
        double baseIr = salarioBruto - vlrInss;
        double vlrIs = baseIr * perIr / 100;
        double salariosLiquido = salarioBruto - vlrInss - vlrIs;

        System.out.println("contribuição inss " + vlrInss);
        System.out.println("declaração de Ir " + vlrIs);
        System.out.println("seu salario será " + salariosLiquido);

    }
}
