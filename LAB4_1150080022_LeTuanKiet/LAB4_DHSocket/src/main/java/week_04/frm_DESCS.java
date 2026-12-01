package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class frm_DESCS extends javax.swing.JFrame {

    private JTextField txt_key;
    private JButton btn_alicekey;
    private JButton btn_bobkey;
    private JTextArea txt_plaintext;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_save;
    private JButton btn_open;
    private JLabel lbl_status;

    public frm_DESCS() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("DESCS - DES với khóa Diffie-Hellman");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("MÃ HÓA DES BẰNG KHÓA CHUNG DIFFIE-HELLMAN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        root.add(lblTitle, gbc);

        // Row 1: Key (HEX)
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Key (HEX):"), gbc);

        JPanel keyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        txt_key = new JTextField();
        txt_key.setPreferredSize(new Dimension(200, 28));
        keyPanel.add(txt_key);

        btn_alicekey = new JButton("Open Alice's Key");
        btn_alicekey.setPreferredSize(new Dimension(160, 30));
        btn_alicekey.addActionListener(this::btn_alicekeyActionPerformed);
        keyPanel.add(btn_alicekey);

        btn_bobkey = new JButton("Open Bob's Key");
        btn_bobkey.setPreferredSize(new Dimension(160, 30));
        btn_bobkey.addActionListener(this::btn_bobkeyActionPerformed);
        keyPanel.add(btn_bobkey);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(keyPanel, gbc);

        // Row 2: Plaintext
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        root.add(new JLabel("Plaintext:"), gbc);

        txt_plaintext = new JTextArea(4, 50);
        txt_plaintext.setLineWrap(true);
        JScrollPane sp1 = new JScrollPane(txt_plaintext);
        sp1.setPreferredSize(new Dimension(560, 80));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(sp1, gbc);

        // Row 3: Ciphertext
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Ciphertext:"), gbc);

        txt_ciphertext = new JTextArea(4, 50);
        txt_ciphertext.setLineWrap(true);
        JScrollPane sp2 = new JScrollPane(txt_ciphertext);
        sp2.setPreferredSize(new Dimension(560, 80));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(sp2, gbc);

        // Row 4: Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_encrypt = new JButton("Encrypt");
        btn_encrypt.setPreferredSize(new Dimension(100, 30));
        btn_encrypt.addActionListener(this::btn_encryptActionPerformed);
        btnPanel.add(btn_encrypt);

        btn_decrypt = new JButton("Decrypt");
        btn_decrypt.setPreferredSize(new Dimension(100, 30));
        btn_decrypt.addActionListener(this::btn_decryptActionPerformed);
        btnPanel.add(btn_decrypt);

        btn_save = new JButton("Save to File");
        btn_save.setPreferredSize(new Dimension(130, 30));
        btn_save.addActionListener(this::btn_saveActionPerformed);
        btnPanel.add(btn_save);

        btn_open = new JButton("Open File");
        btn_open.setPreferredSize(new Dimension(120, 30));
        btn_open.addActionListener(this::btn_openActionPerformed);
        btnPanel.add(btn_open);

        gbc.gridy = 4;
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        root.add(btnPanel, gbc);

        // Row 5: Status
        lbl_status = new JLabel("Bấm Open Alice's Key hoặc Open Bob's Key.");
        lbl_status.setPreferredSize(new Dimension(560, 36));
        gbc.gridy = 5;
        gbc.gridx = 1;
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(700, 380));
    }

    private void btn_alicekeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("A.txt"));
            lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_bobkeyActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_key.setText(LocalExchange.loadText("B.txt"));
            lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptActionPerformed(java.awt.event.ActionEvent evt) {
        String plaintext = txt_plaintext.getText();
        try {
            txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));
            lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));
            lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu: " + path);
        }
    }

    private void btn_openActionPerformed(java.awt.event.ActionEvent evt) {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở: " + path);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_DESCS().setVisible(true));
    }
}
