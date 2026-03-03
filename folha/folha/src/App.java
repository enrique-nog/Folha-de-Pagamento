public class App {
    public static void main(String[] args) throws Exception {
        
        String[] nomes = {"Ana", "Bruno", "Carlos", "Daniela", "Eduardo"};
        String[] cargos = {"Analista", "Gerente", "Auxiliar", "Supervisor", "Diretor"};
        double[] salarios = {3000, 8000, 1800, 4500, 15000};
        double totalFolhaBruto, totalFolhaLiquido;
        totalFolhaBruto = totalFolhaLiquido = 0;

        for (int i=0; i<nomes.length; i++) {
            FolhaPagamento fp = new FolhaPagamento(nomes[i], cargos[i], salarios[i]);
            fp.gerarHolerite();
            totalFolhaBruto += salarios[i];
            totalFolhaLiquido += fp.calcularSalarioLiquido();
        }

        System.out.println("Total Folha Bruta: " + FolhaPagamento.formatarMoeda(totalFolhaBruto));
        System.out.println("Total Folha Líquida: " + FolhaPagamento.formatarMoeda(totalFolhaLiquido));
    }
}
