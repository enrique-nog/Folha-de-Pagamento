import java.text.NumberFormat;
import java.util.Locale;

public class FolhaPagamento {

    private String nome;
    private String cargo;
    private double salarioBruto;

    public FolhaPagamento(String nome, String cargo, double salarioBruto) {
        this.nome = nome;
        this.cargo = cargo;
        this.salarioBruto = salarioBruto;
    }

    public static String formatarMoeda(double valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return nf.format(valor);
    }

    public double calcularINSS() {
        return salarioBruto * 0.08;
    }

    public double calcularFGTS() {
        return salarioBruto * 0.08;
    }

    public double calcularIR() {
        return salarioBruto * 0.11;
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularINSS() - calcularIR();
    }

    public void gerarHolerite() {
        System.out.println("===================================");
        System.out.println("      HOLERITE DO FUNCIONÁRIO      ");
        System.out.println("===================================");
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário Bruto: " + formatarMoeda(salarioBruto));
        System.out.println("INSS: " + formatarMoeda(calcularINSS()));
        System.out.println("FGTS (depósito): " + formatarMoeda(calcularFGTS()));
        System.out.println("IR: " + formatarMoeda(calcularIR()));
        System.out.println("Salário Líquido: " + formatarMoeda(calcularSalarioLiquido()));
        System.out.println("===================================\n");

    }
}