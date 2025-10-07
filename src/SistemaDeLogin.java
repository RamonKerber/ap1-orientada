import javax.swing.JOptionPane;

public class SistemaDeLogin {
    public static void main(String[] args) {
        String loginCorreto = "java8";
        String senhaCorreta = "java8";
        int tentativas = 3;

        while (tentativas > 0) {
            String login = JOptionPane.showInputDialog("Digite o login:");
            String senha = JOptionPane.showInputDialog("Digite a senha:");

            if (login.equals(loginCorreto) && senha.equals(senhaCorreta)) {
                JOptionPane.showMessageDialog(null, "Acesso concedido! Bem-vindo ao sistema.");
                return;
            } else {
                tentativas--;
                JOptionPane.showMessageDialog(null, "Login ou senha incorretos. Tentativas restantes: " + tentativas);
            }
        }

        JOptionPane.showMessageDialog(null, "Acesso bloqueado! Número máximo de tentativas atingido.");
    }
}