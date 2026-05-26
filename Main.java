import javax.swing.*;

public class Main{
    public static void main(String[] args) {
        JFrame tela = new JFrame();
        JButton botao = new JButton("Clique aqui");

        tela.add(botao);
        // tamanho
        tela.setSize(800, 600);
        tela.setName("missil");
        // encerra o programa quando fechar a janela
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setVisible(true);
    }

}

