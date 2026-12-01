package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.KeyPair;
import java.security.PublicKey;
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

public class frm_Bob extends javax.swing.JFrame {

    private KeyPair myKeys;     // cặp khóa DH của Bob (khóa riêng chỉ nằm trong bộ nhớ)
    private PublicKey peerKey;  // khóa công khai của Alice
    private byte[] secret;      // bí mật chung

    private JButton btn_generate;
    private JTextArea txt_mykey;
    private JButton btn_display;
    private JTextArea txt_peerkey;
    private JButton btn_secret;
    private JTextArea txt_secret;
    private JTextField txt_fingerprint;
    private JButton btn_encryptkey;
    private JTextField txt_deskey;
    private JLabel lbl_status;

    public frm_Bob() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Bob - Diffie-Hellman");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("BOB - TRAO ĐỔI KHÓA DIFFIE-HELLMAN");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        root.add(lblTitle, gbc);

        // Row 1: Bob's Key Generate
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 1;
        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_generate = new JButton("Bob's Key Generate");
        btn_generate.setPreferredSize(new Dimension(200, 30));
        btn_generate.addActionListener(this::btn_generateActionPerformed);
        p1.add(btn_generate);
        p1.add(new JLabel("→ lưu data_lab4\\B.pub"));
        root.add(p1, gbc);

        // Row 2: Bob public key
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Bob public key:"), gbc);

        txt_mykey = new JTextArea(3, 50);
        txt_mykey.setLineWrap(true);
        txt_mykey.setEditable(false);
        JScrollPane sp1 = new JScrollPane(txt_mykey);
        sp1.setPreferredSize(new Dimension(560, 56));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(sp1, gbc);

        // Row 3: Alice's Key Display
        gbc.gridy = 3;
        gbc.gridx = 1;
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_display = new JButton("Alice's Key Display");
        btn_display.setPreferredSize(new Dimension(200, 30));
        btn_display.addActionListener(this::btn_displayActionPerformed);
        p2.add(btn_display);
        p2.add(new JLabel("← đọc data_lab4\\A.pub"));
        root.add(p2, gbc);

        // Row 4: Alice public key
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Alice public key:"), gbc);

        txt_peerkey = new JTextArea(3, 50);
        txt_peerkey.setLineWrap(true);
        txt_peerkey.setEditable(false);
        JScrollPane sp2 = new JScrollPane(txt_peerkey);
        sp2.setPreferredSize(new Dimension(560, 56));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(sp2, gbc);

        // Row 5: Make Secret Key
        gbc.gridy = 5;
        gbc.gridx = 1;
        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_secret = new JButton("Make Secret Key");
        btn_secret.setPreferredSize(new Dimension(200, 30));
        btn_secret.addActionListener(this::btn_secretActionPerformed);
        p3.add(btn_secret);
        root.add(p3, gbc);

        // Row 6: Shared secret
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Shared secret:"), gbc);

        txt_secret = new JTextArea(3, 50);
        txt_secret.setLineWrap(true);
        txt_secret.setEditable(false);
        JScrollPane sp3 = new JScrollPane(txt_secret);
        sp3.setPreferredSize(new Dimension(560, 56));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(sp3, gbc);

        // Row 7: Fingerprint
        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Vân tay SHA-256:"), gbc);

        JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        txt_fingerprint = new JTextField();
        txt_fingerprint.setPreferredSize(new Dimension(200, 28));
        txt_fingerprint.setEditable(false);
        p4.add(txt_fingerprint);
        p4.add(new JLabel("(so sánh với form bên kia: phải giống nhau)"));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(p4, gbc);

        // Row 8: Encrypt Secret Key
        gbc.gridy = 8;
        gbc.gridx = 1;
        JPanel p5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_encryptkey = new JButton("Encrypt Secret Key");
        btn_encryptkey.setPreferredSize(new Dimension(200, 30));
        btn_encryptkey.addActionListener(this::btn_encryptkeyActionPerformed);
        p5.add(btn_encryptkey);
        p5.add(new JLabel("→ tạo khóa DES, lưu data_lab4\\B.txt"));
        root.add(p5, gbc);

        // Row 9: DES key
        gbc.gridy = 9;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Khóa DES (HEX):"), gbc);

        JPanel p6 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        txt_deskey = new JTextField();
        txt_deskey.setPreferredSize(new Dimension(200, 28));
        txt_deskey.setEditable(false);
        p6.add(txt_deskey);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(p6, gbc);

        // Row 10: Status
        lbl_status = new JLabel("Sẵn sàng.");
        lbl_status.setPreferredSize(new Dimension(600, 38));
        gbc.gridy = 10;
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(740, 560));
    }

    private void btn_generateActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub");
            myKeys = CryptoUtil.generateDhKeyPair(aliceKey); // Bob dùng CÙNG p, g của Alice
            LocalExchange.savePublicKey("B.pub", myKeys.getPublic());
            txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));
            txt_mykey.setCaretPosition(0);
            secret = null;
            txt_secret.setText("");
            txt_fingerprint.setText("");
            txt_deskey.setText("");
            lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "
                    + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_displayActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            peerKey = LocalExchange.loadPublicKey("A.pub");
            txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded()));
            txt_peerkey.setCaretPosition(0);
            lbl_status.setText("Đã đọc khóa công khai của Alice. "
                    + HistoryDao.tryInsert("Bob", "READ_A.PUB", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_secretActionPerformed(java.awt.event.ActionEvent evt) {
        if (myKeys == null || peerKey == null) {
            JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display trước.");
            return;
        }
        try {
            secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey);
            txt_secret.setText(CryptoUtil.toHex(secret));
            txt_secret.setCaretPosition(0);
            txt_fingerprint.setText(CryptoUtil.fingerprint(secret));
            lbl_status.setText("Bí mật chung " + secret.length + " byte. "
                    + HistoryDao.tryInsert("Bob", "MAKE_SECRET", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_encryptkeyActionPerformed(java.awt.event.ActionEvent evt) {
        if (secret == null) {
            JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");
            return;
        }
        try {
            String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret));
            LocalExchange.saveText("B.txt", desKey);
            txt_deskey.setText(desKey);
            lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "
                    + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");
        } catch (Exception ex) {
            HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_Bob().setVisible(true));
    }
}
