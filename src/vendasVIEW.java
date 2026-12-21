import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 * Tela de Vendas: exibe apenas os produtos com status "Vendido".
 */
public class vendasVIEW extends javax.swing.JFrame {

    public vendasVIEW() {
        initComponents();
        listarProdutosVendidos();
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vendas");

        jLabel1 = new javax.swing.JLabel("Produtos Vendidos", javax.swing.SwingConstants.CENTER);
        jLabel1.setFont(new java.awt.Font("Serif", java.awt.Font.PLAIN, 28));

        tabelaVendas = new javax.swing.JTable();
        tabelaVendas.setModel(new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "Nome", "Valor", "Status"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        jScrollPane1 = new javax.swing.JScrollPane(tabelaVendas);

        btnVoltar = new javax.swing.JButton("Voltar");
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });

        javax.swing.JPanel rodape = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        rodape.add(btnVoltar);

        javax.swing.JPanel conteudo = new javax.swing.JPanel(new java.awt.BorderLayout(10, 10));
        conteudo.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));
        conteudo.add(jLabel1, java.awt.BorderLayout.NORTH);
        conteudo.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        conteudo.add(rodape, java.awt.BorderLayout.SOUTH);

        setContentPane(conteudo);
        setSize(560, 480);
        setLocationRelativeTo(null);
    }

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }

    private void listarProdutosVendidos() {
        try {
            ProdutosDAO produtosdao = new ProdutosDAO();

            DefaultTableModel model = (DefaultTableModel) tabelaVendas.getModel();
            model.setNumRows(0);

            ArrayList<ProdutosDTO> vendidos = produtosdao.listarProdutosVendidos();

            for (int i = 0; i < vendidos.size(); i++) {
                model.addRow(new Object[]{
                    vendidos.get(i).getId(),
                    vendidos.get(i).getNome(),
                    vendidos.get(i).getValor(),
                    vendidos.get(i).getStatus()
                });
            }
        } catch (Exception e) {
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new vendasVIEW().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelaVendas;
}
