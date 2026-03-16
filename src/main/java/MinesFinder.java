import javax.swing.*;
import java.awt.event.ActionEvent;

public class MinesFinder extends JFrame {


    private JPanel painelPrincipal;
    private JButton btnJogoDificil;
    private JButton btnJogoFacil;
    private JButton btnJogoMedio;
    private JButton btnSair;



    public MinesFinder(String title) {
        super(title);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(painelPrincipal);

        pack();
        btnSair.addActionListener(this::btnSairActionPerformed);
        btnJogoFacil.addActionListener(this::btnJogoFacilActionPerformed);
        btnJogoMedio.addActionListener(this::btnJogoMedioActionPerformed);
        btnJogoDificil.addActionListener(this::btnJogoDificilActionPerformed);
    }

    private void btnSairActionPerformed(ActionEvent e) {
        System.exit(0);
    }

    private void btnJogoFacilActionPerformed(java.awt.event.ActionEvent evt) {
        var janela = new JanelaDeJogo(new JPanel(), new CampoMinado(9, 9, 10));
        janela.setVisible(true); // se não foi executado no construtor…
        }

    private void btnJogoMedioActionPerformed(ActionEvent e) {
        var janela = new JanelaDeJogo(new JPanel(), new CampoMinado(15, 15, 16));
        janela.setVisible(true);

    }

    private void btnJogoDificilActionPerformed(ActionEvent e) {
        var janela = new JanelaDeJogo(new JPanel(), new CampoMinado(100, 100, 1000));
        janela.setVisible(true);
    }

    public static void main(String[] args) {
        new MinesFinder("MinesFinder").setVisible(true);
    }
}