import javax.swing.JOptionPane;

public class SistemaDeAvaliacao {
    public static void main(String[] args) {
        double prova1 = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota da Prova 1:"));
        double prova2 = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota da Prova 2:"));
        double trabalho = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota do Trabalho:"));

        double media = (prova1 + prova2 + trabalho) / 3;
        String status = (media >= 6) ? "Aprovado" : "Reprovado";

        JOptionPane.showMessageDialog(null, String.format("Média: %.2f\nStatus: %s", media, status));
    }
}