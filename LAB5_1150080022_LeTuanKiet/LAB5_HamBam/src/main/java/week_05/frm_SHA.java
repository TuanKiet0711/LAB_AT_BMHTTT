package week_05;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class frm_SHA extends JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Plaintext:"), gbc);

        txt_plaintext = new JTextArea(2, 48);
        txt_plaintext.setLineWrap(true);
        JScrollPane spPlain = new JScrollPane(txt_plaintext);
        spPlain.setPreferredSize(new Dimension(540, 60));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(spPlain, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_sha = new JButton("SHA Hash");
        btn_sha.setPreferredSize(new Dimension(130, 30));
        btn_sha.addActionListener(e -> btn_shaActionPerformed());
        btnPanel.add(btn_sha);
        gbc.gridx = 1; gbc.gridy = 2;
        panel.add(btnPanel, gbc);

        Font mono = new Font("Monospaced", Font.PLAIN, 12);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("SHA-1:"), gbc);
        txt_sha1 = new JTextArea(1, 48);
        txt_sha1.setLineWrap(true);
        txt_sha1.setEditable(false);
        txt_sha1.setFont(mono);
        JScrollPane sp1 = new JScrollPane(txt_sha1);
        sp1.setPreferredSize(new Dimension(540, 42));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(sp1, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0;
        panel.add(new JLabel("SHA-256:"), gbc);
        txt_sha256 = new JTextArea(1, 48);
        txt_sha256.setLineWrap(true);
        txt_sha256.setEditable(false);
        txt_sha256.setFont(mono);
        JScrollPane sp256 = new JScrollPane(txt_sha256);
        sp256.setPreferredSize(new Dimension(540, 42));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(sp256, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        panel.add(new JLabel("SHA-512:"), gbc);
        txt_sha512 = new JTextArea(2, 48);
        txt_sha512.setLineWrap(true);
        txt_sha512.setEditable(false);
        txt_sha512.setFont(mono);
        JScrollPane sp512 = new JScrollPane(txt_sha512);
        sp512.setPreferredSize(new Dimension(540, 62));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(sp512, gbc);

        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setPreferredSize(new Dimension(540, 36));
        gbc.gridx = 1; gbc.gridy = 6;
        panel.add(lbl_status, gbc);

        setContentPane(panel);
        pack();
    }

    private void btn_shaActionPerformed() {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText())
                    + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}
